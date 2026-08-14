package org.example.grid.element;

import org.example.enums.ElementType;
import org.example.grid.element.building.*;
import org.example.grid.element.infrastructure.*;

import java.util.Objects;

public class ElementFactory {

    //COSTRUTTORE dell'oggetto factory su cui poi verrà chiamato il "factory method"
    public ElementFactory() {}

    //FACTORY METHOD: restituisce un CityElement di tipo ICityElement in funzione del TIPO passatogli in input
    public ICityElement create(ElementType type) {
        // Lancia NullPointerException con messaggio custom qualora gli si passi un oggetto "null"
        Objects.requireNonNull(type, "ElementType must not be null");
        return switch (type) {
            case RESIDENTIAL -> new Residential() ;
            case INDUSTRIAL  -> new Industrial() ;
            case COMMERCIAL  -> new Commercial() ;
            case PARK        -> new Park() ;
            case ROAD        -> new Road() ;
            case POWER_PLANT -> new PowerPlant() ;
        } ;
    }
}
