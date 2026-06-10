package com.facient.cx.user.model.response;

public record ApiResponse<T>(boolean success,String message, T data) {
}
