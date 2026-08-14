package org.example.helpers;

// Classe helper/DTO che rappresenta la versione serializzabile del CityState. Nonostante contenga gli stessi
// campi e gli stessi metodi "getter", questo è un oggetto con una responsabilità diversa, dimostrata dal fatto che
// non ha (e non deve avere) metodi "setter" (che invece sono presenti in CityState, in quanto unico responsabile
// della conservazione e variazione dei parametri della città).

public class CityStateDTO {

    private final int budget;
    private final int population;
    private final float pollution;
    private final float happiness;
    private final int currentTick;

    public CityStateDTO(int budget, int population, float pollution, float happiness, int currentTick) {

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

    public float getPollution() {
        return this.pollution;
    }

    public float getHappiness() {
        return this.happiness;
    }

    public int getCurrentTick() {
        return this.currentTick;
    }
}
