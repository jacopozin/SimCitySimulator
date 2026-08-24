package org.example.model.grid.element.building;

import org.example.model.grid.element.CityElement;

// NOTA: questa è una classe vuota che serve solo per mantenere una suddivisione tra Buildings e Infrastructures
public abstract class Building extends CityElement {

    // Costruttore accessibile solo alle classi concrete Commercial, Industrial e Residential

    /**
     * Costruttore accessibile solo alle classi concrete Commercial, Industrial e Residential
     */
    protected Building(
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