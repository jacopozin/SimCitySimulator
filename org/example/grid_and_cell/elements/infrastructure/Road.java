package elements.infrastructure;

import elements.AbstractCityElement;

public class Road extends AbstractCityElement.Infrastructure {

    public Road(float cost) {
        super("Road", cost);
    }

    @Override
    public String getDescription() {
        return "Road infrastructure";
    }
}
