package org.example.grid.element.infrastructure;

public class PowerPlant extends Infrastructure{

    public PowerPlant(String name, float cost) {
        super(name, cost);
    }

    @Override
    public String getDescription() {
        return "Electricity generator";
    }
}
