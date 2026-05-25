package org.example.grid;

public class CellAlreadyOccupiedException extends RuntimeException {
    public CellAlreadyOccupiedException() {
        super("Cell is not empty");
    }
}
