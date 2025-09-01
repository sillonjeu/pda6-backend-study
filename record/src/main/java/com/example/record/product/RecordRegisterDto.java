package com.example.record.product;

import lombok.Getter;
import java.time.LocalDate;
import com.example.record.Record;

@Getter
public class RecordRegisterDto {
    private String title;
    private String artist;
    private int price;
    private LocalDate releaseDate;

    public Record toEntity() {
        return new Record(title, artist, price, releaseDate);
    }
}