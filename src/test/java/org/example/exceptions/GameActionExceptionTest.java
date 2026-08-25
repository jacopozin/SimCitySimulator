package org.example.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class GameActionExceptionTest {

    @Test
    void constructorShouldPreserveMessageAndCause() {
        RuntimeException cause = new RuntimeException("original cause");
        GameActionException exception = new GameActionException("game action failed", cause);

        assertEquals("game action failed", exception.getMessage());
        assertSame(cause, exception.getCause());
    }
}
