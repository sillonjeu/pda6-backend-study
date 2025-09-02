package com.example.record.user;

import lombok.Getter;

@Getter
public class UserSignUpResponseDto {
    private final String name;

    public UserSignUpResponseDto(User user) {
        this.name = user.getName();
    }
}
