package com.example.record.demo;

import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.Map;

@Repository
public class DemoRepository {
    private final Map<Long, String> store = new HashMap<>();

    public void save(Long id, String name) {
        store.put(id, name);
    }

    public String findById(Long id) {
        return store.get(id);
    }
}
