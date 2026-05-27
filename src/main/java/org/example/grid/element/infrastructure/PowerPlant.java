package org.example.grid.element.infrastructure;

import org.example.grid.element.CityElement;

public class PowerPlant extends CityElement {

    public PowerPlant(CityElement.Builder builder){
        super(builder);
    }

    /*
    private PowerPlant(String name, float cost, float budget, float population, float happiness, float pollution) {
        super("POWERPLANT//" + name, cost, budget, population, happiness, pollution);
    }

     */

    @Override
    public String getDescription() {
        return "Electricity Generator";
    }

    /*
    public static PowerPlant createCoalPowerPlant(){
        return new PowerPlant("Coal", 1000f, 0f, 0f, -50f, 50f);
    }

    public static PowerPlant createNuclearPowerPlant(){
        return new PowerPlant("Nuclear", 5000f, 0f, 0f, 20f, 0f);
    }

     */
}
