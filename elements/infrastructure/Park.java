package org.example.elements.infrastructure;

import org.example.elements.AbstractCityElement;

import java.util.List;

public class Park extends AbstractCityElement.Infrastructure {

    public Park(float cost) {
        super("Park", cost, List.of(
                //new Effect(IndicatorType.HAPPINESS, 200)
        ));
    }

    @Override
    public String getDescription() {
        return "Park element";
    }
}
