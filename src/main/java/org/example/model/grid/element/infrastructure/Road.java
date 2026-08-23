package org.example.model.grid.element.infrastructure;

import org.example.enums.ElementType;

public class Road extends Infrastructure {

    // Road:
    // placement -> cost 10
    // tick      -> maintenance cost -1
    public Road() {
        super(
                10,     // baseCost
                0,      // basePopulation
                0,      // basePollution
                0,      // baseHappiness
                -1,     // budgetDelta
                0,      // populationDelta
                0,      // pollutionDelta
                0       // happinessDelta
        );
    }

    @Override
    public ElementType getType() {
        return ElementType.ROAD;
    }
}