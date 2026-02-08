package com.finwise.authservice.exception;

import org.springframework.http.HttpStatus;

public class BusinessException extends RuntimeException {

    private final HttpStatus status;
    private final String code;

    public BusinessException(HttpStatus status, String code) {
        super(code); // loglarda görünmesi için
        this.status = status;
        this.code = code;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }

    // Helper factories
    public static BusinessException conflict(String code) {
        return new BusinessException(HttpStatus.CONFLICT, code);
    }

    public static BusinessException unauthorized(String code) {
        return new BusinessException(HttpStatus.UNAUTHORIZED, code);
    }

    public static BusinessException notFound(String code) {
        return new BusinessException(HttpStatus.NOT_FOUND, code);
    }
}
