package com.arelqis.bank.commons.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BusinessExceptionTest {

    @Test
    void shouldCreateExceptionWithCodeAndMessage() {
        BusinessException exception = new BusinessException(
                "BUSINESS_ERROR",
                "A business rule was violated"
        );

        assertEquals("BUSINESS_ERROR", exception.getCode());
        assertEquals("A business rule was violated", exception.getMessage());
    }

    @Test
    void shouldPreserveOriginalCause() {
        RuntimeException cause = new RuntimeException("Original error");

        BusinessException exception = new BusinessException(
                "BUSINESS_ERROR",
                "A business rule was violated",
                cause
        );

        assertEquals(cause, exception.getCause());
    }

    @Test
    void shouldNotAllowBlankCode() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new BusinessException(" ", "A business rule was violated")
        );
    }

    @Test
    void shouldNotAllowBlankMessage() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new BusinessException("BUSINESS_ERROR", " ")
        );
    }
}
