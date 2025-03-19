package com.example.demo.products.adapters;

import com.example.demo.products.controller.ProductRequest;
import com.example.demo.products.controller.ProductResponse;
import com.example.demo.products.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products") //recurso siempre en plural
@Tag(name = "Products Controller", description = "Endpoints for Products")
public class ProductsController {

    ProductService productService;

    ProductsController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/")
    @Operation(summary = " Get All Products", description = "Gets all products", responses = {
            @ApiResponse(responseCode = "200", description= "Successfull Operation"),
            @ApiResponse(responseCode = "500", description= "Internal Server Error")
    })
    public ResponseEntity<List<ProductResponse>> getProducts() {
        List<ProductResponse> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    @Operation(summary = " Get Product", description = "Get a product", responses = {
            @ApiResponse(responseCode = "200", description= "Successfull Operation"),
            @ApiResponse(responseCode = "500", description= "Internal Server Error")
    })
    public ResponseEntity<ProductResponse> getProductsbyId(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PostMapping("/")
    @Operation(summary = "Create Product", description = "Create a new product", responses = {
            @ApiResponse(responseCode = "201", description= "Product Created"),
            @ApiResponse(responseCode = "500", description= "Internal Server Error")
    })
    public ResponseEntity<ProductResponse> createProducts(@RequestBody ProductRequest products) {
        ProductResponse created = productService.createProduct(products);
        return ResponseEntity.created(URI.create(("/api/v1/products" + created.id()))).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = " Update Product", description = "Update a product", responses = {
            @ApiResponse(responseCode = "200", description= "Successfull Operation"),
            @ApiResponse(responseCode = "500", description= "Internal Server Error")
    })
    public ResponseEntity<ProductResponse> putProducts(@PathVariable Long id, @RequestBody ProductRequest products) {
        ProductResponse product = productService.updateProduct(id,products);
        return ResponseEntity.ok(product);

    }

    @DeleteMapping("/{id}")
    @Operation(summary = " Delete Product", description = "Delete a product", responses = {
            @ApiResponse(responseCode = "204", description= "Successfull Operation"),
            @ApiResponse(responseCode = "500", description= "Internal Server Error")
    })
    public ResponseEntity<Void> deleteProducts(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    @Operation(summary = " Update Product", description = "Update a product", responses = {
            @ApiResponse(responseCode = "200", description= "Successfull Operation"),
            @ApiResponse(responseCode = "500", description= "Internal Server Error")
    })
    public ResponseEntity<ProductResponse> patchProducts(@PathVariable Long id, @RequestBody ProductRequest products) {
        ProductResponse productFinal = productService.patchProduct(id,products);
        return ResponseEntity.ok(productFinal);

    }

}
