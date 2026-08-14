package org.example.exceptions;

public class InvalidPositionException extends Exception {
    public InvalidPositionException() {
        super("Specified position is invalid");
    }
}
