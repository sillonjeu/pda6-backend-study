package com.example.record.product;

import lombok.Getter;

import java.time.LocalDate;

@Getter
public class Product {

    private final Integer id;
    private final String name;
    private final Long price;
    private final String artist;
    private final LocalDate releaseDate;

    public Product(Integer id, String name, Long price, String artist, LocalDate releaseDate) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.artist = artist;
        this.releaseDate = releaseDate;
    }
}
