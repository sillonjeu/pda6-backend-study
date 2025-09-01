package com.example.record.product;

import lombok.Getter;

import java.time.LocalDate;

@Getter
public class ProductResponseDTO {
    private int id;
    private String title;
    private String artist;
    private int price;
    private LocalDate releaseDate;

    public ProductResponseDTO(String title, String artist, int price, LocalDate releaseDate) {
        this.title = title;
        this.artist = artist;
        this.price = price;
        this.releaseDate = releaseDate;
    }
}
