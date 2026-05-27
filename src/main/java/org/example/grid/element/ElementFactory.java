package org.example.grid.element;

import org.example.grid.element.infrastructure.Park;
import org.example.grid.element.infrastructure.PowerPlant;
import org.example.grid.element.infrastructure.Road;

public class ElementFactory {

    // Da sistemare i costruttori di ciascuna classe per avere nome finale formattato:
    // "CATEGORIA//NOME", ad esempio "ROAD//Highway", "POWERPLANT//Nuclear"

    public static Road road() {
        return new Road(new CityElement.Builder("Highway", 100f, 0));
    }

    public static Road highway() {
        return new Road(new CityElement.Builder("Road", 1000f, 0)
                .pollution(10f)
                .happiness(-10f));
    }

    public static Park park() {
        return new Park(new CityElement.Builder("Park", 200f, 0)
                .budget(20f)
                .happiness(100f)
                .pollution(-5f));
    }

    public static PowerPlant nuclearPowerPlant() {
        return new PowerPlant(new CityElement.Builder("Nuclear", 5000f, 0)
                .happiness(20f));
    }

    public static PowerPlant coalPowerPlant() {
        return new PowerPlant(new CityElement.Builder("Coal", 1000f, 0)
                .happiness(-50f)
                .pollution(50f));
    }
}
