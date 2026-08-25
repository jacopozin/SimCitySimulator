package org.example.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class InsufficientBudgetExceptionTest {

    @Test
    void constructorShouldSetFixedMessage() {
        InsufficientBudgetException exception = new InsufficientBudgetException();

        assertEquals("Not enough budget", exception.getMessage());
        assertNull(exception.getCause());
    }
}
