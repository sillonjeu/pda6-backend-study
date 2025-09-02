package com.example.record.user;

import com.example.record.utils.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public UserLoginResponseDto login(@RequestBody UserLoginRequestDto userLoginRequestDto) {
        // System.out.println("컨트롤러");
        return userService.login(userLoginRequestDto);
    }

    @PostMapping("/users")
    public ApiResponse<UserSignUpResponseDto> signup(@RequestBody UserSignUpRequestDto requestDto) {
        return ApiResponse.success(userService.saveUser(requestDto));
    }
}
