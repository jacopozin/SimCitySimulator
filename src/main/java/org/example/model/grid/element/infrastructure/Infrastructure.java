package org.example.model.grid.element.infrastructure;

import org.example.model.grid.element.CityElement;

// NOTA: questa è una classe vuota che serve solo per mantenere una suddivisione tra Buildings e Infrastructures
public abstract class Infrastructure extends CityElement {

    /**
     * Costruttore accessibile solo alle sottoclassi concrete Park, PowerPlant e Road
     */
    protected Infrastructure(
            int baseCost,
            int basePopulation,
            int basePollution,
            int baseHappiness,
            int budgetDelta,
            int populationDelta,
            int pollutionDelta,
            int happinessDelta
    ) {
        super(
                baseCost,
                basePopulation,
                basePollution,
                baseHappiness,
                budgetDelta,
                populationDelta,
                pollutionDelta,
                happinessDelta
        );
    }
}