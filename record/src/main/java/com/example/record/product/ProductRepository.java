package com.example.record.product;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.example.record.product.Record;

@Repository
public class ProductRepository {
    private final Map<Integer, Record> db = new HashMap<>();
    private int id = 1;

    public ProductRepository() {
        System.out.println("Test sout");
    }

    public Record getProduct(int productId) {
//        if (db.get(productId) != null) {
//            return db.get(productId);
//        }
//        return "존재하지 않는 상품Id 입니다";
        return db.get(productId);
    }

    public List<Record> getProducts() {
        return new ArrayList<>(db.values());
    }

//    public String saveProduct(String productName) {
//        db.put(id, productName);
//        return db.get(id++);
//    }

    public Record saveProduct(Record record) {
        db.put(id, record);
        return db.get(id++);
    }
}
