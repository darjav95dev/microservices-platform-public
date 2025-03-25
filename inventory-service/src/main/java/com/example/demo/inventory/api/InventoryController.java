package com.example.demo.inventory.api;

import com.example.demo.inventory.adapters.InventoryRequest;
import com.example.demo.inventory.adapters.InventoryResponse;
import com.example.demo.inventory.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory") //recurso siempre en plural
@Tag(name = "Inventory Controller", description = "Endpoints for Inventory")
public class InventoryController {

    InventoryService inventoryService;

    InventoryController(InventoryService inventoryService){
        this.inventoryService = inventoryService;
    }

    @GetMapping("/")
    @Operation(summary = " Get All Products", description = "Gets all products", responses = {
            @ApiResponse(responseCode = "200", description= "Successfull Operation"),
            @ApiResponse(responseCode = "500", description= "Internal Server Error")
    })
    public ResponseEntity<List<InventoryResponse>> getAllInventary() {
        List<InventoryResponse> inventoryAll = inventoryService.getAllInventory();
        return ResponseEntity.ok(inventoryAll);
    }


    @PostMapping("/")
    @Operation(summary = "Add Product", description = "Add inventory a product", responses = {
            @ApiResponse(responseCode = "201", description= "Product Created"),
            @ApiResponse(responseCode = "500", description= "Internal Server Error")
    })
    public ResponseEntity<InventoryResponse> createStockInventary(@RequestBody InventoryRequest inventory) {
        InventoryResponse created = inventoryService.createStock(inventory);
        return ResponseEntity.created(URI.create(("/api/v1/inventory" + created.id()))).body(created);
    }

    @PutMapping("/")
    @Operation(summary = " Update Product", description = "Update a product", responses = {
            @ApiResponse(responseCode = "200", description= "Successfull Operation"),
            @ApiResponse(responseCode = "500", description= "Internal Server Error")
    })
    public ResponseEntity<InventoryResponse> updateStockInventory(@RequestBody InventoryRequest stock) {
        InventoryResponse stockFinal = inventoryService.updateStock(stock.id(),stock.quantity());
        return ResponseEntity.ok(stockFinal);

    }
}
