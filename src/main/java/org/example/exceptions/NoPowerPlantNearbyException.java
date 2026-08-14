package org.example.exceptions;

public class NoPowerPlantNearbyException extends Exception {
    public NoPowerPlantNearbyException() {
        super("There is no power plants nearby");
    }
}
