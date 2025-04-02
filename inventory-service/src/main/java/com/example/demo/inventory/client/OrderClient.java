package com.example.demo.inventory.client;

import com.example.demo.inventory.client.adapters.OrderResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(contextId = "ordersServiceClient",name = "orders-service", url = "${orders.service.url}")
public interface OrderClient {

    @GetMapping("/{id}")
    OrderResponse getOrderById(@PathVariable("id") Long id,
                               @RequestHeader("X-Service-Name") String serviceName);
}
