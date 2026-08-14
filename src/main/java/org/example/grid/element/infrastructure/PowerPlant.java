package org.example.grid.element.infrastructure;

import org.example.enums.ElementType;

public class PowerPlant extends Infrastructure {

    public PowerPlant() {
        super(0, 0, 0, 0, 0, 0, 0, 0);
    }

    @Override
    public ElementType getType() {
        return ElementType.POWER_PLANT;
    }
}