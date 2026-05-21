package org.example.grid.element.infrastructure;

public class Road extends Infrastructure {

    public Road(float cost) {
        super("Road", cost);
    }

    @Override
    public String getDescription() {
        return "Road infrastructure";
    }
}
