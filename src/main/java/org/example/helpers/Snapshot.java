package org.example.helpers;

import org.example.enums.PolicyType;

// Classe helper/DTO contenente le metriche rilevanti che possono/devono cambiare all'avanzare dei tick
// (un'oggetto Snapshot viene consegnato agli observer col metodo "update")

public class Snapshot {

    private final int budget;
    private final int population;
    private final float pollution;
    private final float happiness;
    private final int currentTick;
    private final PolicyType activePolicyType;

    public Snapshot(int budget, int population, float pollution,
                    float happiness, int currentTick, PolicyType activePolicyType) {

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

    public float getPollution() {
        return this.pollution;
    }

    public float getHappiness() {
        return this.happiness;
    }

    public int getCurrentTick() {
        return this.currentTick;
    }

    public PolicyType getActivePolicyType() {
        return this.activePolicyType;
    }
}
