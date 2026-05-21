package org.example.grid.elements.infrastructure;

public class Road extends Infrastructure {

    public Road(float cost) {
        super("Road", cost);
    }

    @Override
    public String getDescription() {
        return "Road infrastructure";
    }
}
