package com.example.record.product;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.example.record.Record;

@Repository
public class ProductRepository {
    private final Map<Integer, Record> db
            = new HashMap<>();
    private int id = 1;

    public ProductRepository() {
        System.out.println("호호호호");

        // 더미 데이터
        for (int i = 1; i <= 30; i++) {
            Record record = new Record("Title " + i, "Artist " + i, 10000 + i * 100, LocalDate.now());
            record.setSaleprice(record.getPrice() - 300); // 예시
            record.setBadges(new ArrayList<>(List.of("CD", "예약")));
            record.setProductType(i % 2 == 0 ? "국내CD" : "수입CD");
            record.setImageUrl("https://example.com/img" + i + ".jpg");
            record.setIsAvailable(i % 3 != 0);
            saveProduct(record);
        }
    }

    public Record getProduct(int id) {
        return db.get(id);
    }

    public List<Record> getProducts() {
        return new ArrayList<>(db.values());
    }

    public Record saveProduct(Record record) {
        record.setId(id);
        db.put(id, record);
        return db.get(id++);
    }

    public PageResponseDto getPageProduct(int pageNum, int offset) {
        List<Record> all = db.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(Map.Entry::getValue)
                .toList();

        int start = Math.max(0, (pageNum - 1) * offset);
        int end = Math.min(all.size(), start + offset);
        List<Record> page = start < end ? all.subList(start, end) : List.of();

        List<ProductItemDto> items = page.stream().map(r -> {
            ProductItemDto d = new ProductItemDto();
            d.productId   = r.getId();
            d.productName = r.getTitle();
            d.price       = r.getPrice();
            d.salePrice   = r.getSaleprice();
            d.label       = null;
            d.badges      = r.getBadges();
            d.productType = r.getProductType();
            d.ImageUrl    = r.getImageUrl();
            d.isAvailable = Boolean.TRUE.equals(r.getIsAvailable());
            return d;
        }).toList();

        PageResponseDto resp = new PageResponseDto();
        resp.items = items;
        resp.pageNum = pageNum;
        resp.productAmount = items.size();
        resp.hasNextpage = end < all.size();
        return resp;
    }
}
