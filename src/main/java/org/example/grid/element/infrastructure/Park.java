package org.example.grid.element.infrastructure;

public class Park extends Infrastructure {

    public Park(float cost) {
        super("Park", cost);
    }

    @Override
    public String getDescription() {
        return "Park element";
    }
}
