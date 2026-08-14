package org.example.grid.element.building;

import org.example.enums.ElementType;

public class Residential extends Building {

    public Residential() {
        super(0, 0, 0, 0, 0, 0, 0, 0);
    }

    @Override
    public ElementType getType() {
        return ElementType.RESIDENTIAL;
    }
}