package org.example.model.grid.element;

import org.example.enums.ElementType;
import org.example.model.grid.element.building.Commercial;
import org.example.model.grid.element.building.Industrial;
import org.example.model.grid.element.building.Residential;
import org.example.model.grid.element.infrastructure.Park;
import org.example.model.grid.element.infrastructure.PowerPlant;
import org.example.model.grid.element.infrastructure.Road;

import java.util.Objects;

public class ElementFactory {

    // COSTRUTTORE dell'oggetto factory su cui poi verrà chiamato il "factory method"
    public ElementFactory() {}

    /**
     * FACTORY METHOD
     * @return CityElement di tipo ICityElement in funzione dell'ElementType fornito in input
     */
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
