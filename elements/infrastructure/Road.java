package org.example.elements.infrastructure;

import org.example.elements.AbstractCityElement;

public class Road extends AbstractCityElement.Infrastructure {

    public Road(float cost) {
        super("Road", cost);
    }

    @Override
    public String getDescription() {
        return "Road infrastructure";
    }
}
