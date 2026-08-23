package org.example.model.grid.element.building;

import org.example.enums.ElementType;

public class Industrial extends Building {

    // Industrial:
    // placement -> cost 60, pollution +4, happiness -2
    // tick      -> budget +15, pollution +3, happiness -1
    public Industrial() {
        super(
                60,     // baseCost
                0,      // basePopulation
                4,      // basePollution
                -2,     // baseHappiness
                15,     // budgetDelta
                0,      // populationDelta
                3,      // pollutionDelta
                -1      // happinessDelta
        );
    }

    @Override
    public ElementType getType() {
        return ElementType.INDUSTRIAL;
    }
}