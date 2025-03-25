package com.example.demo.products.service;

import com.example.demo.products.controller.ProductRequest;
import com.example.demo.products.controller.ProductResponse;
import com.example.demo.products.entities.Product;
import com.example.demo.products.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    ProductRepository productRepository;

    ProductServiceImpl(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    @Override
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll().stream()
                .map(product -> {
                    return new ProductResponse(product.getName(), product.getDescription(), product.getPrice(), product.getId());
                })
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponse getProductById(Long id) {

        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        return new ProductResponse(product.getName(), product.getDescription(), product.getPrice(), product.getId());
    }

    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = new Product();
        product.setDescription(productRequest.description());
        product.setName(productRequest.name());
        product.setPrice(productRequest.price());
        Product productSave = productRepository.save(product);

        return new ProductResponse(productSave.getName(),productSave.getDescription(),productSave.getPrice(),productSave.getId());
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest productRequest) {

        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        product.setName(productRequest.name());
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());
        productRepository.save(product);
        return new ProductResponse(product.getName(), product.getDescription(), product.getPrice(), product.getId());

    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        productRepository.delete(product);
    }

    @Override
    public ProductResponse patchProduct(Long id, ProductRequest productRequest) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        product.setName(productRequest.name());
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());
        productRepository.save(product);
        return new ProductResponse(product.getName(), product.getDescription(), product.getPrice(), product.getId());
    }



}

