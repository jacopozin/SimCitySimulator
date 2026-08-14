package org.example.grid.element.building;

import org.example.enums.ElementType;

public class Commercial extends Building {

    public Commercial() {
        super(0, 0, 0, 0, 0, 0, 0, 0);
    }

    @Override
    public ElementType getType() {
        return ElementType.COMMERCIAL;
    }
}