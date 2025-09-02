package com.example.record.user;

import lombok.Getter;

@Getter
public class UserLoginResponseDto {
    private final String id;

    public UserLoginResponseDto(User user) {
        this.id = user.getId();   // ← User에서 꺼내서 세팅
    }
}
