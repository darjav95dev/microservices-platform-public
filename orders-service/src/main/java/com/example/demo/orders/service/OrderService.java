package com.example.demo.orders.service;

import com.example.demo.orders.api.adapters.OrderRequest;
import com.example.demo.orders.api.adapters.OrderResponse;
import com.example.demo.orders.api.adapters.UpdateOrderRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {

    public Page<OrderResponse> getOrders(Pageable pageable);
    public OrderResponse getOrder(Long id);
    public OrderResponse createOrder(OrderRequest request);
    public OrderResponse updateOrder(Long id, UpdateOrderRequest request);
    public OrderResponse cancelOrder(Long id);

}
