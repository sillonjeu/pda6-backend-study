package com.example.record.product;

import java.time.LocalDate;

public class ProductResponse {
    public Integer id;
    public String name;
    public Long price;
    public String artist;
    public LocalDate releaseDate;

    public static ProductResponse from(Product p) {
        ProductResponse r = new ProductResponse();
        r.id = p.getId();
        r.name = p.getName();
        r.price = p.getPrice();
        r.artist = p.getArtist();
        r.releaseDate = p.getReleaseDate();
        return r;
    }
}
