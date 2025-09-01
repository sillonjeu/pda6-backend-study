package com.example.record.product;

import java.time.LocalDate;

public class ProductRequestDTO {
    public record productRequestDTO(String title, String artist, int price, LocalDate releaseDate) {

    }
}


