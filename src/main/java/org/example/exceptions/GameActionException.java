package org.example.exceptions;

public class GameActionException extends Exception {
    public GameActionException(String message, Throwable cause) {
        super(message, cause);
    }
}
