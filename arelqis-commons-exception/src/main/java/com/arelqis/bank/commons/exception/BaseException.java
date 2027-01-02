package com.arelqis.bank.commons.exception;

import java.util.Objects;

public abstract class BaseException extends RuntimeException {

    private final String code;

    protected BaseException(ErrorCode errorCode, String message) {
        super(requireNotBlank(message, "Exception message cannot be blank"));
        this.code = resolveCode(errorCode);
    }

    protected BaseException(ErrorCode errorCode, String message, Throwable cause) {
        super(requireNotBlank(message, "Exception message cannot be blank"), cause);
        this.code = resolveCode(errorCode);
    }

    private static String requireNotBlank(String value, String message) {
        Objects.requireNonNull(value, message);

        if (value.isBlank()) {
            throw new IllegalArgumentException(message);
        }

        return value;
    }

    private static String resolveCode(ErrorCode errorCode) {
        Objects.requireNonNull(errorCode, "Exception error code cannot be null");

        return requireNotBlank(
            errorCode.getCode(),
            "Exception code cannot be blank"
        );
    }

    public String getCode() {
        return code;
    }
}
