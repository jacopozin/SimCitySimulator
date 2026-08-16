package org.example.helpers;

// Rappresentazione serializzabile del CityState.
// Contiene soltanto dati e nessuna logica di dominio.
public class CityStateDTO {

    private final int budget;
    private final int population;
    private final int pollution;
    private final int happiness;
    private final int currentTick;

    public CityStateDTO(
            int budget,
            int population,
            int pollution,
            int happiness,
            int currentTick
    ) {
        this.budget = budget;
        this.population = population;
        this.pollution = pollution;
        this.happiness = happiness;
        this.currentTick = currentTick;
    }

    public int getBudget() {
        return this.budget;
    }

    public int getPopulation() {
        return this.population;
    }

    public int getPollution() {
        return this.pollution;
    }

    public int getHappiness() {
        return this.happiness;
    }

    public int getCurrentTick() {
        return this.currentTick;
    }
}