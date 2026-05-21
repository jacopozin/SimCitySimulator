package org.example.grid.elements;

import org.example.grid.elements.building.*;
import org.example.grid.elements.infrastructure.*;

public interface ICityElement {

    /**
     * Ritorna il nome dell'element
     */
    String getName();

    /**
     * Ritorna una copia del costo di costruzione di questo Element
     */
    float getCost();

    /**
     * Ritorna una descrizione dell'Element. Va implementato per ciascuna classe, nel nostro caso sara' compito delle
     * classi specifiche, come {@link Commercial}, {@link Park}
     */
    String getDescription();

    float getBudgetDelta();

    float getPopulationDelta();

    float getHappinessDelta();

    float getPollutionDelta();
}
