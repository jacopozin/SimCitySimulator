package org.example.city;

public class CityState {

    private int budget;
    private int population;
    private float pollution;
    private float happiness;
    private int currentTick;

    public CityState(
            int budget,
            int population,
            float pollution,
            float happiness,
            int currentTick
    ) {
        this.budget = budget;
        this.population = population;
        this.pollution = correctPercentage(roundValue(pollution));
        this.happiness = correctPercentage(roundValue(happiness));
        this.currentTick = currentTick;
    }

    public void applyBudgetDelta(int delta) {
        budget += delta;
    }

    public void applyPopulationDelta(int delta) {
        population += delta;
    }

    public void applyPollutionDelta(float delta) {
        pollution = correctPercentage(
                roundValue(pollution + delta)
        );
    }

    public void applyHappinessDelta(float delta) {
        happiness = correctPercentage(
                roundValue(happiness + delta)
        );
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

    public float getPollution() {
        return pollution;
    }

    public float getHappiness() {
        return happiness;
    }

    public int getCurrentTick() {
        return currentTick;
    }

    private float roundValue(float value) {
        return Math.round(value * 100) / 100.0f;
    }

    private float correctPercentage(float value) {
        if (value < 0.0f) {
            return 0.0f;
        }

        if (value > 100.0f) {
            return 100.0f;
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