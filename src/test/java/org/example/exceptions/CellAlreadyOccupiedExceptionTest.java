package org.example.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class CellAlreadyOccupiedExceptionTest {

    @Test
    void constructorShouldSetFixedMessage() {
        CellAlreadyOccupiedException exception = new CellAlreadyOccupiedException();

        assertEquals("Cell is not empty", exception.getMessage());
        assertNull(exception.getCause());
    }
}
