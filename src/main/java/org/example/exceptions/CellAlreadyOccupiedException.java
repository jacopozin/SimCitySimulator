package org.example.exceptions;

public class CellAlreadyOccupiedException extends Exception {
    public CellAlreadyOccupiedException() {
        super("Cell is not empty");
    }
}
