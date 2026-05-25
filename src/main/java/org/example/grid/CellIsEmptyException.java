package org.example.grid;

public class CellIsEmptyException extends RuntimeException {
    public CellIsEmptyException() {
        super("Cell is empty");
    }
}
