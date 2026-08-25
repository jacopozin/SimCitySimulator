package org.example.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class InvalidPositionExceptionTest {

    @Test
    void constructorShouldSetFixedMessage() {
        InvalidPositionException exception = new InvalidPositionException();

        assertEquals("Specified position is invalid", exception.getMessage());
        assertNull(exception.getCause());
    }
}
