package com.example.record.user;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSignUpRequestDto {

    private String id;
    private String pw;
    private String name;
    private String mbti;

    public User toEntity() {
        return new User(
                this.id,
                this.pw,
                this.name,
                this.mbti
        );
    }
}
