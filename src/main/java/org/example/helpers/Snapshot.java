package org.example.helpers;

import org.example.enums.PolicyType;

// Classe helper/DTO contenente le metriche rilevanti
// che possono cambiare all'avanzare dei tick
public class Snapshot {

    private final int budget;
    private final int population;
    private final int pollution;
    private final int happiness;
    private final int currentTick;
    private final PolicyType activePolicyType;

    public Snapshot(
            int budget,
            int population,
            int pollution,
            int happiness,
            int currentTick,
            PolicyType activePolicyType
    ) {
        this.budget = budget;
        this.population = population;
        this.pollution = pollution;
        this.happiness = happiness;
        this.currentTick = currentTick;
        this.activePolicyType = activePolicyType;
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

    public PolicyType getActivePolicyType() {
        return this.activePolicyType;
    }
}