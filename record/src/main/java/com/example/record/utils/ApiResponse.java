package com.example.record.utils;

import lombok.Getter;

@Getter
public class ApiResponse<A> {
    // 성공 여부
    // 응답 데이터 (각종 DTO)
    // 에러 메세지

    // 집가고싶어유
    private final boolean success;
    private final A response;
    private final String errorMessage;

    public ApiResponse(boolean success, A response, String errorMessage) {
        this.success = success;
        this.response = response;
        this.errorMessage = errorMessage;
    }

    // T data의 T는 누가 결정하는 것인지? -> public static <T>
    // static이라는 건 위에가 메모리에 올라가던 말던 상관없고, 얘대로 노는 것
    // 타입을 선정하는건 public static <T> 이긴 한데, 키는 success(T data)가 된다.
    // 왜? 어짜피 받아서 사용하는 값이기에 .. 어떻게 값이 오는지가 중요하다.
    public static <T> ApiResponse<T> success(T data){
        return new ApiResponse<>(true, data, null);
    }

    public static <T> ApiResponse<T> fail(String errorMessage) {
        return new ApiResponse<>(false, null, errorMessage);
    }
}
