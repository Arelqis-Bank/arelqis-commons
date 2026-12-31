package com.arelqis.bank.commons.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class BaseExceptionTest {

    @Test
    void shouldCreateExceptionWithCodeAndMessage() {
        TestException exception = new TestException(
                "USER_NOT_FOUND",
                "User not found"
        );

        assertEquals("USER_NOT_FOUND", exception.getCode());
        assertEquals("User not found", exception.getMessage());
    }

    @Test
    void shouldNotAllowNullCode() {
        assertThrows(
                NullPointerException.class,
                () -> new TestException(null, "User not found")
        );
    }

    @Test
    void shouldNotAllowBlankCode() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new TestException(" ", "User not found")
        );
    }

    @Test
    void shouldNotAllowNullMessage() {
        assertThrows(
                NullPointerException.class,
                () -> new TestException("USER_NOT_FOUND", null)
        );
    }

    @Test
    void shouldNotAllowBlankMessage() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new TestException("USER_NOT_FOUND", " ")
        );
    }

    @Test
    void shouldPreserveOriginalCause() {
        RuntimeException originalCause =
                new RuntimeException("Database connection failed");

        TestException exception = new TestException(
                "USER_CREATION_FAILED",
                "Unable to create user",
                originalCause
        );

        assertEquals("USER_CREATION_FAILED", exception.getCode());
        assertEquals("Unable to create user", exception.getMessage());
        assertSame(originalCause, exception.getCause());
    }

    private static class TestException extends BaseException {

        protected TestException(String code, String message) {
            super(code, message);
        }

        protected TestException(String code, String message, Throwable cause) {
            super(code, message, cause);
        }
    }
}
