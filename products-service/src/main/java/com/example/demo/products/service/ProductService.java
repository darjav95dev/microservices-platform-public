package com.example.demo.products.service;

import com.example.demo.products.controller.ProductRequest;
import com.example.demo.products.controller.ProductResponse;

import java.util.List;

public interface ProductService {

    public List<ProductResponse> getAllProducts();
    public ProductResponse getProductById(Long id);
    public ProductResponse createProduct(ProductRequest productRequest);
    public ProductResponse updateProduct(Long id, ProductRequest productRequest) ;
    public void deleteProduct(Long id) ;
    public ProductResponse patchProduct(Long id, ProductRequest productRequest);


}
