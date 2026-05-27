package org.example.grid.element;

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
     * Ritorna i "residenti" dell'Element
     */
    int getCapacity();

    /**
     * Ritorna una descrizione dell'Element. Va implementato per ciascuna classe
     */
    String getDescription();

    float getBudgetDelta();

    float getPopulationDelta();

    float getHappinessDelta();

    float getPollutionDelta();
}
