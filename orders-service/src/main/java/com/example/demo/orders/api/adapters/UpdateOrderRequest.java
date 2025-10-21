package com.example.demo.orders.api.adapters;

import java.util.List;

public record UpdateOrderRequest(List<OrderItemRequest> items) {
}

