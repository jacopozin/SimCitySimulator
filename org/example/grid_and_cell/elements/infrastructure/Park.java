package grid_and_cell.elements.infrastructure;

import grid_and_cell.elements.AbstractCityElement;

public class Park extends AbstractCityElement.Infrastructure {

    public Park(float cost) {
        super("Park", cost);
    }

    @Override
    public String getDescription() {
        return "Park element";
    }
}
