package org.example.grid.element.building;

import org.example.grid.element.CityElement;

public abstract class Building extends CityElement {

    //costruttore accessibile solo alle classi concrete (ossia Commercial, Industrial e Residential)
    protected Building(int baseCost, int basePopulation, double basePollution, double baseHappiness, int budgetDelta, int populationDelta, double pollutionDelta, double happinessDelta) {
        super(baseCost, basePopulation, basePollution, baseHappiness, budgetDelta, populationDelta, pollutionDelta, happinessDelta);
    }
}
//NOTA: questa è una classe vuota che serve solo per mantenere una certa suddivisione tra i buildings e le infrastructures
//Potrebbe essere utile dividerle in caso volessimo implementare comportamenti comuni solo ad una categoria di placeable,
//oppure in caso volessimo introdurre un'altra categoria.