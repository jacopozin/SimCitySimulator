package org.example.model.grid.element.building;

import org.example.enums.ElementType;

public class Residential extends Building {

    // Residential:
    // placement -> cost 40, population +10, pollution +1, happiness +2
    // tick      -> population +2
    public Residential() {
        super(
                40,     // baseCost
                10,     // basePopulation
                1,      // basePollution
                2,      // baseHappiness
                0,      // budgetDelta
                2,      // populationDelta
                0,      // pollutionDelta
                0       // happinessDelta
        );
    }

    @Override
    public ElementType getType() {
        return ElementType.RESIDENTIAL;
    }
}