package io.lionpa.cathour.util;

import org.springframework.http.HttpStatus;

public class Response<T> {
    private final boolean success;
    private final String message;
    private final T data;
    private final HttpStatus status;

    private Response(boolean success, String message, T data, HttpStatus status) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.status = status;
    }

    public static <T> Response<T> ok(T data) {
        return new Response<>(true, null, data, HttpStatus.OK);
    }

    public static <T> Response<T> created() {
        return new Response<>(true, null, null, HttpStatus.CREATED);
    }

    public static <T> Response<T> badRequest(String message) {
        return new Response<>(false, message, null, HttpStatus.BAD_REQUEST);
    }

    public static <T> Response<T> badRequest(T body, String message) {
        return new Response<>(false, message, body, HttpStatus.BAD_REQUEST);
    }

    public static <T> Response<T> unauthorized() {
        return new Response<>(false, "User is unauthorized", null, HttpStatus.UNAUTHORIZED);
    }

    public static <T> Response<T> gone() {
        return new Response<>(false, null, null, HttpStatus.GONE);
    }

    // Геттеры
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public HttpStatus getStatus() { return status; }
}
