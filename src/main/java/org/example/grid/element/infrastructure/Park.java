package org.example.grid.element.infrastructure;

import org.example.enums.ElementType;

public class Park extends Infrastructure {

    public Park() {
        super(0, 0, 0, 0, 0, 0, 0, 0);
    }

    @Override
    public ElementType getType() {
        return ElementType.PARK;
    }
}