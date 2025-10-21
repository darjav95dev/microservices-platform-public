package com.example.demo.orders.api.adapters;

import java.util.List;

public record OrderRequest(List<OrderItemRequest> items) { }

