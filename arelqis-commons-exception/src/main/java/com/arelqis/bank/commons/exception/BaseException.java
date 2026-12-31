package com.arelqis.bank.commons.exception;

import java.util.Objects;

public abstract class BaseException extends RuntimeException {

    private final String code;

    protected BaseException(String code, String message) {
        super(requireNotBlank(message, "Exception message cannot be blank"));
        this.code = requireNotBlank(code, "Exception code cannot be blank");
    }

    protected BaseException(String code, String message, Throwable cause) {
        super(requireNotBlank(message, "Exception message cannot be blank"), cause);
        this.code = requireNotBlank(code, "Exception code cannot be blank");
    }

    public String getCode() {
        return code;
    }

    private static String requireNotBlank(String value, String message) {
        Objects.requireNonNull(value, message);

        if (value.isBlank()) {
            throw new IllegalArgumentException(message);
        }

        return value;
    }
}
