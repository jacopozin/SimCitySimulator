package org.example.model.city;

public class CityState {

    private int budget;
    private int population;
    private int pollution;
    private int happiness;
    private int currentTick;

    public CityState(
            int budget,
            int population,
            int pollution,
            int happiness,
            int currentTick
    ) {
        // Il costruttore lancia IllegalArgumentException qualora si cerchi di costruire un CityState
        // di parametri negativi (invalidi)
        if (budget < 0 || population < 0 || pollution < 0 || happiness < 0 || currentTick < 0) {
            throw new IllegalArgumentException("CityState parameters must not be negative");
        }
        this.budget = budget;
        this.population = population;
        this.pollution = pollution;
        this.happiness = happiness;
        this.currentTick = currentTick;
    }

    // I metodi apply...Delta contengono un "check" che impedisce ai parametri
    // di essere negativi
    public void applyBudgetDelta(int delta) {
        this.budget = Math.max(0, this.budget + delta);
    }

    public void applyPopulationDelta(int delta) {
        this.population = Math.max(0, this.population + delta);
    }

    public void applyPollutionDelta(int delta) {
        this.pollution = Math.max(0, this.pollution + delta);
    }

    public void applyHappinessDelta(int delta) {
        this.happiness = Math.max(0, this.happiness + delta);
    }

    // NOTA: il metodo incrementTick è più che sufficiente in quanto per il load
    // viene usato direttamente il costruttore. incrementTick quindi viene usato solo
    // durante advanceTick()
    public void incrementTick() {
        currentTick += 1;
    }

    public int getBudget() {
        return budget;
    }

    public int getPopulation() {
        return population;
    }

    public int getPollution() {
        return pollution;
    }

    public int getHappiness() {
        return happiness;
    }

    public int getCurrentTick() {
        return currentTick;
    }

}