package com.example.record;

import com.example.record.utils.ApiResponse;

class A {

}

class B {

}

public class GenericDemo {

    public static void main(String[] args) {
        ApiResponse<A> apiResponse = new ApiResponse<>(
                true, new A(), "test"
        );
        System.out.println(apiResponse.getErrorMessage());
        System.out.println(ApiResponse.success(new B()).getErrorMessage());
    }
}
