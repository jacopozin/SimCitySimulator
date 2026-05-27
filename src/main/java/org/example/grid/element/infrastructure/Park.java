package org.example.grid.element.infrastructure;

import org.example.grid.element.CityElement;

public class Park extends CityElement {

    public Park(CityElement.Builder builder){
        super(builder);
    }

    /*
    private Park(String name, float cost, float budget, float population, float happiness, float pollution) {
        super("PARK//" + name, cost, budget, population, happiness, pollution);
    }

     */

    @Override
    public String getDescription() {
        return "Park";
    }

    /*
    public static Park createPark(){
        return new Park("Park", 200f, 20f, 0f, 100, -5f);
    }

     */
}
