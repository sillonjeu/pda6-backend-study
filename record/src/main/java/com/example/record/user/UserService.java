package com.example.record.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserLoginResponseDto login(UserLoginRequestDto userLoginRequestDto) {
        User user = userLoginRequestDto.toEntity();
        // System.out.println("서비스");
        return userRepository.findUser(user);
    }

    public UserSignUpResponseDto saveUser(UserSignUpRequestDto requestDto) {
        User user = requestDto.toEntity();
        User savedUser = userRepository.saveUser(user);
        return new UserSignUpResponseDto(savedUser);
    }
}
