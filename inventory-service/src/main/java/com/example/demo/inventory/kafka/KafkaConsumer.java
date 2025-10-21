package com.example.demo.inventory.kafka;

import com.example.demo.inventory.adapters.InventoryResponse;
import com.example.demo.inventory.client.OrderClient;
import com.example.demo.inventory.client.adapters.OrderResponse;
import com.example.demo.inventory.service.InventoryService;
import com.example.demo.shared.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);
    private final InventoryService inventoryService;
    private final OrderClient orderClient;
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public KafkaConsumer(InventoryService inventoryService, OrderClient orderClient,KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.inventoryService = inventoryService;
        this.orderClient = orderClient;
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "orders-topic", groupId = "inventory-group")
    public void consumeOrderEvent(OrderEvent orderEvent) {
        logger.info("📥 Received order event: {}", orderEvent);
        OrderResponse orderResponse = orderClient.getOrderById(orderEvent.id(),"inventory-service");
        if (orderResponse != null) {
            orderResponse.items().forEach(item -> {
                InventoryResponse inventoryFinal = inventoryService.updateStock(item.productId(),item.quantity().intValue());
                if (inventoryFinal!=null) {
                    logger.info("✅ Inventory updated successfully for product ID: {}", item.productId());
                } else {
                    logger.warn("⚠️ Inventory update failed for product ID: {}", item.productId());
                }
            });
            // Enviar mensaje de confirmación
            OrderEvent orderFinal = new OrderEvent(orderEvent.id(),"PROCESSED",orderEvent.items());
//            kafkaTemplate.send("orders-topic", orderFinal);
        } else {
            logger.warn("⚠️ Order not found for order ID: {}", orderEvent.id());
            // Enviar mensaje de error de tipo OrderEvent
            OrderEvent errorEvent = new OrderEvent(orderEvent.id(), "NOT_FOUND", orderEvent.items());
//            kafkaTemplate.send("orders-topic",errorEvent);
        }
    }
}