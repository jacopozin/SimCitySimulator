package org.example.grid.element.infrastructure;

import org.example.grid.element.CityElement;

public abstract class Infrastructure extends CityElement {

    //costruttore accessibile solo alle sottoclassi concrete (ossia Park, PowerPlant e Road)
    protected Infrastructure(int baseCost, int basePopulation, double basePollution, double baseHappiness, int budgetDelta, int populationDelta, double pollutionDelta, double happinessDelta) {
        super(baseCost, basePopulation, basePollution, baseHappiness, budgetDelta, populationDelta, pollutionDelta, happinessDelta);
    }
}
//NOTA: questa è una classe vuota che serve solo per mantenere una certa suddivisione tra i buildings e le infrastructures
//Potrebbe essere utile dividerle in caso volessimo implementare comportamenti comuni solo ad una categoria di placeable,
//oppure in caso volessimo introdurre un'altra categoria.