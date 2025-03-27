package com.example.demo.orders.service;

import com.example.demo.orders.api.adapters.OrderRequest;
import com.example.demo.orders.api.adapters.OrderResponse;
import com.example.demo.orders.api.adapters.UpdateOrderRequest;
import com.example.demo.orders.clients.ProductClient;
import com.example.demo.orders.entities.Order;
import com.example.demo.orders.entities.OrderItem;
import com.example.demo.orders.entities.OrderStatus;
import com.example.demo.orders.exceptions.InvalidOrderException;
import com.example.demo.orders.exceptions.OrderNotFoundException;
import com.example.demo.orders.kafka.KafkaProducer;
import com.example.demo.orders.repository.OrderRepository;
import com.example.demo.shared.OrderEvent;
import com.example.demo.shared.OrderEventItem;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private static final String ORDER_NOT_FOUND = "Order not found";
    private static final String PRODUCTS_SERVICE = "productsService";
    private static final String PRODUCTS_SERVICE_RETRY = "productsServiceRetry";


    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    private final KafkaProducer kafkaProducer;

    public OrderServiceImpl(OrderRepository orderRepository,
                            ProductClient productClient, KafkaProducer kafkaProducer) {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
        this.kafkaProducer = kafkaProducer;
    }

    @Override
    public Page<OrderResponse> getOrders(Pageable pageable) {
        return orderRepository.findAll(pageable)
                .map(order -> new OrderResponse(
                        order.getId(),
                        order.getStatus().name(),
                        order.getItems().stream()
                                .map(item -> new OrderResponse.OrderItemResponse(item.getId(), item.getProductId(), item.getQuantity()))
                                .toList()
                ));
    }

    @Override
    public OrderResponse getOrder(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException(ORDER_NOT_FOUND));
        return new OrderResponse(
                order.getId(),
                order.getStatus().name(),
                order.getItems().stream()
                        .map(item -> new OrderResponse.OrderItemResponse(
                                item.getId(),
                                item.getProductId(),
                                item.getQuantity()))
                        .toList()
        );
    }

    @Transactional
    @Override
    @Retry(name = PRODUCTS_SERVICE_RETRY, fallbackMethod = "createOrderFallback")
    @CircuitBreaker(name = PRODUCTS_SERVICE, fallbackMethod = "createOrderFallback")
    public OrderResponse createOrder(OrderRequest request) {
        // Validate all products exist (Synchronous call to `products-service`)
        request.items().forEach(item -> productClient.getProductById(item.productId()));

        Order order = Order.builder()
                .status(OrderStatus.NEW)
                .items(new ArrayList<>())
                .build();

        Order finalOrder = order;
        List<OrderItem> items = request.items().stream()
                .map(itemRequest -> OrderItem.builder()
                        .order(finalOrder)
                        .productId(itemRequest.productId())
                        .quantity(itemRequest.quantity())
                        .build())
                .toList();

        order.setItems(items);
        order = orderRepository.save(order);

        // Crear la lista de OrderEventItem
        List<OrderEventItem> itemsList = order.getItems().stream()
                .map(item -> new OrderEventItem(item.getProductId(), item.getQuantity().intValue()))
                .toList();

        // Publish Order Event to Kafka (Async)
        kafkaProducer.publishOrderEvent(new OrderEvent(
                order.getId(),
                order.getStatus().name(),
                itemsList
        ));

        return new OrderResponse(
                order.getId(),
                order.getStatus().name(),
                order.getItems().stream()
                        .map(item -> new OrderResponse.OrderItemResponse(item.getId(), item.getProductId(), item.getQuantity()))
                        .toList()
        );
    }

    public OrderResponse createOrderFallback(OrderRequest request, Throwable ex){
        return new OrderResponse(1L,"FAILED", null);
    }

    @Transactional
    @Override
    public OrderResponse updateOrder(Long id, UpdateOrderRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(ORDER_NOT_FOUND));

        if (order.getStatus() == OrderStatus.CANCELED) {
            throw new InvalidOrderException("Cannot edit a canceled order");
        }

        // Validate all updated products exist
        request.items().forEach(item -> productClient.getProductById(item.productId()));

        order.getItems().clear();
        Order finalOrder = order;
        List<OrderItem> updatedItems = request.items().stream()
                .map(itemRequest -> OrderItem.builder()
                        .order(finalOrder)
                        .productId(itemRequest.productId())
                        .quantity(itemRequest.quantity())
                        .build())
                .toList();

        order.setItems(updatedItems);
        order = orderRepository.save(order);

        return new OrderResponse(
                order.getId(),
                order.getStatus().name(),
                order.getItems().stream()
                        .map(item -> new OrderResponse.OrderItemResponse(item.getId(), item.getProductId(), item.getQuantity()))
                        .toList()
        );
    }

    @Transactional
    @Override
    public OrderResponse cancelOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(ORDER_NOT_FOUND));

        order.setStatus(OrderStatus.CANCELED);
        order = orderRepository.save(order);

        return new OrderResponse(
                order.getId(),
                order.getStatus().name(),
                order.getItems().stream()
                        .map(item -> new OrderResponse.OrderItemResponse(item.getId(), item.getProductId(), item.getQuantity()))
                        .toList()
        );
    }
}

