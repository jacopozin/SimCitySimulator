package org.example.grid.element.building;

import org.example.enums.ElementType;

public class Residential extends Building {

    //Costruttore base cityElement "Residential"
    public Residential() {
        super(0, 0, 0f, 0f, 0, 0, 0f, 0f);
    }

    //override del metodo getType() di CityElement che restituisce il tipo di cityElement
    @Override
    public ElementType getType() {
        return ElementType.RESIDENTIAL;
    }
}
