package org.example.city;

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
        this.budget = budget;
        this.population = population;
        this.pollution = correctPercentage(pollution);
        this.happiness = correctPercentage(happiness);
        this.currentTick = currentTick;
    }

    public void applyBudgetDelta(int delta) {
        budget += delta;
    }

    public void applyPopulationDelta(int delta) {
        population += delta;
    }

    public void applyPollutionDelta(int delta) {
        pollution = correctPercentage(pollution + delta);
    }

    public void applyHappinessDelta(int delta) {
        happiness = correctPercentage(happiness + delta);
    }

    public void applyTickDelta(int delta) {
        currentTick += delta;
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

    private int correctPercentage(int value) {

        if (value < 0) {
            return 0;
        }

        if (value > 100) {
            return 100;
        }

        return value;
    }

    @Override
    public String toString() {
        return "Budget: " + budget + " money"
                + "\nPopulation: " + population + " people"
                + "\nHappiness: " + happiness + " %"
                + "\nPollution: " + pollution + " %"
                + "\nCurrent tick: " + currentTick;
    }
}