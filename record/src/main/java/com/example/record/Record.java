package com.example.record;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class Record {
    private int id;
    private String title;
    private String artist;
    private int price;
    private int saleprice;
    private String label;
    private List<String> badges;
    private String productType;
    private String ImageUrl;
    private Boolean isAvailable;
    private LocalDate releaseDate;
    private LocalDateTime createdAt;

    public Record(String title, String artist, int price, LocalDate releaseDate) {
        this.title = title;
        this.artist = artist;
        this.price = price;
        this.releaseDate = releaseDate;
        createdAt = LocalDateTime.now();
    }

    public Record(int productId, String productName, int price, int saleprice, String label, List<String> badges, String productType, String ImageUrl, boolean isAvailable) {
        this.id = productId;
        this.title = productName;
        this.price = price;
        this.saleprice = saleprice;
        this.label = label;
        this.badges = badges;
        this.productType = productType;
        this.ImageUrl = ImageUrl;
        this.isAvailable = isAvailable;
    }

    @Override
    public String toString() {
        return "Record{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", artist='" + artist + '\'' +
                ", price=" + price +
                ", releaseDate=" + releaseDate +
                '}';
    }
}
