package org.example.grid;

public class InvalidPositionException extends RuntimeException {
    public InvalidPositionException() {
        super("Specified position is invalid");
    }
}
