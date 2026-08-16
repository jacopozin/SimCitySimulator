package org.example.exceptions;

public class InsufficientBudgetException extends Exception {
    public InsufficientBudgetException() {
        super("Not enough budget");
    }
}
