package com.example.record.product;

import java.util.List;
import com.example.record.Record;

public class ProductItemDto {
    public int productId;
    public String productName;
    public int price;
    public int salePrice;
    public String label;
    public List<String> badges;
    public String productType;
    public String ImageUrl;
    public boolean isAvailable;

    public Record toEntity() {
        return new Record(productId, productName, price, salePrice, label, badges, productType, ImageUrl, isAvailable);
    }
}