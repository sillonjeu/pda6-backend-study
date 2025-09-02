package com.example.record.user;

import lombok.Getter;

@Getter
public class UserLoginRequestDto {
    private String id;
    private String pw;

    public User toEntity() {
        return new User(id, pw);
    }
}
