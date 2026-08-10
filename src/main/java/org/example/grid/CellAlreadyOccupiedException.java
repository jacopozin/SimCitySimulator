package org.example.grid;

public class CellAlreadyOccupiedException extends Exception {
    public CellAlreadyOccupiedException() {
        super("Cell is not empty");
    }
}
