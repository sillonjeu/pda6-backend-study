package com.example.record.product;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ProductRepository {
    private final Map<Integer, String> db = new HashMap<>();
    private int id = 1;

    public ProductRepository() {
        System.out.println("Test sout");
    }

    public String getProduct(int productId) {
        if (db.get(productId) != null) {
            return db.get(productId);
        }
        return "존재하지 않는 상품Id 입니다";
    }

    public List<String> getProducts() {
        return new ArrayList<>(db.values());
    }

    public String saveProduct(String productName) {
        db.put(id, productName);
        return db.get(id++);
    }
}
