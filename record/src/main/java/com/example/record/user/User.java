package com.example.record.user;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class User {
    private String id;
    private String pw;
    private String name;
    private String mbti;

    public User(String id, String pw, String name, String mbti) {
        this.id = id;
        this.pw = pw;
        this.name = name;
        this.mbti = mbti;
    }

    public User(String id, String pw) {
        this.id = id;
        this.pw = pw;
    }
}

