package com.example.record.product;

import java.util.List;

public class PageResponseDto {
    public List<ProductItemDto> items;
    public int pageNum;
    public boolean hasNextpage;
    public int productAmount;
}
