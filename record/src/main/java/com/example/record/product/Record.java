package com.example.record.product;
import lombok.Getter;
import java.time.LocalDate;

@Getter
public class Record {
    private int id;
    private String title;
    private String artist;
    private int price;
    private LocalDate releaseDate;

//    public Record(String title) {
//        this.title = title;
//    }

    public String getTitle(String title) {
        return title;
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
