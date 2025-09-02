package com.example.record.user;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class UserRepository {
    private final Map<String, User> db = new HashMap<String, User>();

    public UserRepository() {
        User user = new User("111","222","yujin","infj");
        db.put(user.getId(), user);
    }

    public UserLoginResponseDto findUser(User user) {
        // System.out.println("레포");
        return new UserLoginResponseDto(db.get(user.getId()));
    }

    public User saveUser(User newUser) {
        db.put(newUser.getId(), newUser);
        return db.get(newUser.getId());
    }
}
