package com.example.record.product;

import java.util.List;
import java.util.Map;

// @Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public String getProduct(int productId) {
        return productRepository.getProduct(productId);
    }

    public List<String> getProducts() {
        return productRepository.getProducts();
    }

    public String saveProduct(String productName) {
        return productRepository.saveProduct(productName);
    }
}
