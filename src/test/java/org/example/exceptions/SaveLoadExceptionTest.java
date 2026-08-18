package org.example.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class SaveLoadExceptionTest {

    @Test
    void constructorShouldPreserveMessageAndCause() {

        RuntimeException cause =
                new RuntimeException("original cause");

        SaveLoadException exception =
                new SaveLoadException(
                        "save/load failed",
                        cause
                );

        assertEquals(
                "save/load failed",
                exception.getMessage()
        );

        assertSame(
                cause,
                exception.getCause()
        );
    }
}