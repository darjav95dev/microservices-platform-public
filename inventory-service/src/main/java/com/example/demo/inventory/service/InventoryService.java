package com.example.demo.inventory.service;


import com.example.demo.inventory.adapters.InventoryRequest;
import com.example.demo.inventory.adapters.InventoryResponse;

import java.util.List;

public interface InventoryService {

    InventoryResponse updateStock(Long productId, int quantity);
    InventoryResponse createStock(InventoryRequest inventory);
    public List<InventoryResponse> getAllInventory();

}

