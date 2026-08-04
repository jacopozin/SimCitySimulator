package org.example.grid;

public class InvalidPositionException extends Exception {
    public InvalidPositionException() {
        super("Specified position is invalid");
    }
}
