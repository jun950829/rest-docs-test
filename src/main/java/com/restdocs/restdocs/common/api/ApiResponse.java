package com.restdocs.restdocs.common.api;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ApiResponse<T> {
        private final boolean success;
        private final T data;
        private final ApiError error;

        public static <T> ApiResponse<T> ok(T data) {
            return new ApiResponse<>(true, data, null);
        }

        public static <T> ApiResponse<T> fail(ApiError error) {
            return new ApiResponse<>(false, null ,error);
        }
}
