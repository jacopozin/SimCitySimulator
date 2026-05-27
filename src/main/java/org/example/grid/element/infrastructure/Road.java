package org.example.grid.element.infrastructure;

import org.example.grid.element.CityElement;

public class Road extends CityElement {

    public Road(CityElement.Builder builder){
        super(builder);
    }

    /*
    private Road(String name, float cost, float budget, float population, float happiness, float pollution) {
        super("ROAD//" + name, cost, budget, population, happiness, pollution);
    }

     */

    @Override
    public String getDescription() {
        return "Road Infrastructure";
    }

    /*
    public static Road createHighway(){
        return new Road("Highway", 1000f, 0f, 0f, -10f, 10f);
    }

    public static Road createRoad(){
        return new Road("Road", 100f, 0f, 0f, 0f, 0f);
    }

     */
}
