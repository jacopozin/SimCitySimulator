package org.example.model.grid.element.building;

import org.example.enums.ElementType;

public class Commercial extends Building {

    // Commercial:
    // placement -> cost 50, pollution +1, happiness +2
    // tick      -> budget +10, pollution +1, happiness +1
    public Commercial() {
        super(
                50,     // baseCost
                0,      // basePopulation
                1,      // basePollution
                2,      // baseHappiness
                10,     // budgetDelta
                0,      // populationDelta
                1,      // pollutionDelta
                1       // happinessDelta
        );
    }

    @Override
    public ElementType getType() {
        return ElementType.COMMERCIAL;
    }
}