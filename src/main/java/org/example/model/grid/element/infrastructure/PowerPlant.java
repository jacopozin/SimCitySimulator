package org.example.model.grid.element.infrastructure;

import org.example.enums.ElementType;

public class PowerPlant extends Infrastructure {

    // PowerPlant:
    // placement -> cost 80, pollution +5, happiness -2
    // tick      -> budget -4, pollution +2, happiness -1
    public PowerPlant() {
        super(
                80,     // baseCost
                0,      // basePopulation
                5,      // basePollution
                -2,     // baseHappiness
                -4,     // budgetDelta
                0,      // populationDelta
                2,      // pollutionDelta
                -1      // happinessDelta
        );
    }

    @Override
    public ElementType getType() {
        return ElementType.POWER_PLANT;
    }
}