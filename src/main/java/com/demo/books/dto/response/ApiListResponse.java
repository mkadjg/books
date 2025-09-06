package com.demo.books.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ApiListResponse<T> {
    private boolean success;
    private String message;
    private List<T> data;

    public ApiListResponse() {}

    public ApiListResponse(boolean success, String message, List<T> data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public static <T> ApiListResponse<T> success(List<T> data) {
        return new ApiListResponse<>(true, "Success", data);
    }

    public static <T> ApiListResponse<T> success(String message, List<T> data) {
        return new ApiListResponse<>(true, message, data);
    }

    public static <T> ApiListResponse<T> error(String message) {
        return new ApiListResponse<>(false, message, null);
    }

}
