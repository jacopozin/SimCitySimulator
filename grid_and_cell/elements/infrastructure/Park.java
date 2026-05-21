package org.example.grid_and_cell.elements.infrastructure;

public class Park extends Infrastructure {

    public Park(float cost) {
        super("Park", cost);
    }

    @Override
    public String getDescription() {
        return "Park element";
    }
}
