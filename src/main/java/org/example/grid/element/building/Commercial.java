package org.example.grid.element.building;

import org.example.grid.element.ElementType;

public class Commercial extends Building {

    //Costruttore base del cityElement "Commercial"
    public Commercial() {
        super(0, 0, 0, 0, 0, 0, 0, 0);
    }

    //override del metodo getType() di CityElement che restituisce il tipo di cityElement
    @Override
    public ElementType getType() {
        return ElementType.COMMERCIAL;
    }
}
