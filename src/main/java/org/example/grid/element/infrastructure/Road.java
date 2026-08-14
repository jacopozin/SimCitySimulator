package org.example.grid.element.infrastructure;

import org.example.enums.ElementType;

public class Road extends Infrastructure {

    public Road() {
        super(0, 0, 0, 0, 0, 0, 0, 0);
    }

    @Override
    public ElementType getType() {
        return ElementType.ROAD;
    }
}