package org.example.grid.element.building;

import org.example.enums.ElementType;

public class Industrial extends Building {

    public Industrial() {
        super(0, 0, 0, 0, 0, 0, 0, 0);
    }

    @Override
    public ElementType getType() {
        return ElementType.INDUSTRIAL;
    }
}