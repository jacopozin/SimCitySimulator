package grid_and_cell.elements.infrastructure;

import grid_and_cell.elements.AbstractCityElement;

public class Road extends AbstractCityElement.Infrastructure {

    public Road(float cost) {
        super("Road", cost);
    }

    @Override
    public String getDescription() {
        return "Road infrastructure";
    }
}
