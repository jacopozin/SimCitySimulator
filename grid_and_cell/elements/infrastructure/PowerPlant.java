package org.example.grid_and_cell.elements.infrastructure;

public class PowerPlant extends Infrastructure{

    public PowerPlant(String name, float cost) {
        super(name, cost);
    }

    @Override
    public String getDescription() {
        return "Electricity generator";
    }
}
