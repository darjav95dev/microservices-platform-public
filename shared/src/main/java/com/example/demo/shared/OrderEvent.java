package com.example.demo.shared;
import java.util.List;

public record OrderEvent(Long id, String status, List<OrderEventItem> items) {
}
