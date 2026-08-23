package org.example.model.grid.element.infrastructure;

import org.example.enums.ElementType;

public class Park extends Infrastructure {

    // Park:
    // placement -> cost 30, pollution -2, happiness +6
    // tick      -> budget -2, pollution -2, happiness +2
    public Park() {
        super(
                30,     // baseCost
                0,      // basePopulation
                -2,     // basePollution
                6,      // baseHappiness
                -2,     // budgetDelta
                0,      // populationDelta
                -2,     // pollutionDelta
                2       // happinessDelta
        );
    }

    @Override
    public ElementType getType() {
        return ElementType.PARK;
    }
}