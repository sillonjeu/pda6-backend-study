package com.example.record.product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.record.product.Record;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/product/{id}")
    public Record getProduct(@PathVariable("id") int productId) {
        return productService.getProduct(productId);
    }

    // 전체 상품 조회
    @GetMapping("/products")
    public List<Record> getProducts() {
        return productService.getProducts();
    }

    // 개별 상품 조회
//    @PostMapping("/products")
//    public String registerProduct(@RequestParam("name") String productName) {
//        return productService.saveProduct(productName);
//    }

    @PostMapping("/products")
    public Record registerProduct(@RequestBody Record record) {
        // System.out.println(record.toString());
        return productService.saveProduct(record);
    }
}