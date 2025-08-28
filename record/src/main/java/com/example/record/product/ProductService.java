package com.example.record.product;

import java.util.List;
import java.util.Map;
import com.example.record.product.Record;

// @Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Record getProduct(int productId) {
        return productRepository.getProduct(productId);
    }

    public List<Record> getProducts() {
        return productRepository.getProducts();
    }

//    public String saveProduct(String productName) {
//        return productRepository.saveProduct(productName);
//    }

    public Record saveProduct(Record record) {
        return productRepository.saveProduct(record);
    }

}
