package org.example.grid.element.infrastructure;

import org.example.grid.element.ElementType;

public class Road extends Infrastructure {

    //Costruttore base del cityElement "Road"
    public Road(){
        super(0, 0, 0f, 0f, 0, 0, 0f, 0f);
    }

    //override del metodo getType() di CityElement che restituisce il tipo di cityElement
    @Override
    public ElementType getType() {
        return ElementType.ROAD;
    }
}
