package com.chrisnkl.lmscourseservice.infrastructure.web.response;

import java.lang.invoke.TypeDescriptor;
import java.time.Instant;

public record ApiResponse<T>(

        int status,
        String message,
        T data,
        Instant timestamp

) {

    public static <T> ApiResponse<T> ofStatus(int status, String message) {
        return new ApiResponse<>(status, message, null, Instant.now());
    }

    public static <T> ApiResponse<T> ofStatus(int status, String message, T data) {
        return new ApiResponse<>(status, message, data, Instant.now());
    }

    public static <T> ApiResponse<T> ok(String message) {
        return ofStatus(200, message);
    }

    public static <T> ApiResponse<T> ok(String message, T data) {
        return ofStatus(200, message, data);
    }

    public static <T> ApiResponse<T> created(String message) {
        return ofStatus(201, message);
    }

    public static <T> ApiResponse<T> created(String message, T data) {
        return ofStatus(201, message, data);
    }

    public static <T> ApiResponse<T> accepted(String message) {
        return ofStatus(202, message);
    }

    public static <T> ApiResponse<T> accepted(String message, T data) {
        return ofStatus(202, message, data);
    }

    public static <T> ApiResponse<T> noContent(String message) {
        return ofStatus(204, message);
    }

    public static <T> ApiResponse<T> badRequest(String message) {
        return ofStatus(400, message);
    }

    public static <T> ApiResponse<T> notFound(String message) {
        return ofStatus(404, message);
    }

    public static <T> ApiResponse<T> internalServerError(String message) {
        return ofStatus(500, message);
    }


}
