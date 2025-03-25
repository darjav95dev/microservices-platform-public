package com.example.demo.inventory.service;

import com.example.demo.inventory.adapters.InventoryRequest;
import com.example.demo.inventory.adapters.InventoryResponse;
import com.example.demo.inventory.entities.Inventory;
import com.example.demo.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryServiceImpl(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    @Transactional
    public InventoryResponse updateStock(Long productId, int quantity) {
        Inventory inventory = inventoryRepository.findById(productId).orElseThrow(
                () -> new IllegalArgumentException("Product not found")
        );

        if(inventory.getStock() >= quantity) {
            inventory.setStock(inventory.getStock() - quantity);
            inventoryRepository.save(inventory);
        } else {
            throw new IllegalArgumentException("Not enough stock");
        }
        return new InventoryResponse(inventory.getId(),inventory.getStock());
    }

    @Override
    public InventoryResponse createStock(InventoryRequest inventory) {
        Inventory inventoryFinal = new Inventory(inventory.id(),inventory.quantity());
        inventoryRepository.save(inventoryFinal);
        return new InventoryResponse(inventoryFinal.getId(),inventoryFinal.getStock());
    }

    @Override
    public List<InventoryResponse> getAllInventory() {
        return inventoryRepository.findAll().stream()
                .map(inventory -> {
                    return new InventoryResponse(inventory.getId(), inventory.getStock());
                })
                .collect(Collectors.toList());
    }
}



