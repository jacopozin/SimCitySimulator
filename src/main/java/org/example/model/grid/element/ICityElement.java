package org.example.model.grid.element;

import org.example.enums.ElementType;

public interface ICityElement {

    /**
     * Ritorna il TIPO del cityElement
     */
    ElementType getType();

    //===============================================

    /**
     * Ritorna una copia del COSTO DI COSTRUZIONE di questo cityElement
     */
    int getBaseCost();

    /**
     * Ritorna i "residenti" del cityElement al momento del "placement"
     */
    int getBasePopulation();

    /**
     * Ritorna l'INQUINAMENTO prodotto dal cityElement al momento del "placement"
     */
    int getBasePollution();

    /**
     * Ritorna la FELICITÀ prodotta dal cityElement al momento del "placement"
     */
    int getBaseHappiness();

    //=================================================

    /**
     * Ritorna il GUADAGNO/SPESA del cityElement all'avanzare dei tick
     */
    int getBudgetDelta();

    /**
     * Ritorna la variazione che il cityElement apporta alla POPOLAZIONE
     * all'avanzare dei tick
     */
    int getPopulationDelta();

    /**
     * Ritorna l'INQUINAMENTO che il cityElement produce/diminuisce
     * all'avanzare dei tick
     */
    int getPollutionDelta();

    /**
     * Ritorna la FELICITÀ che apporta il cityElement
     * all'avanzare dei tick
     */
    int getHappinessDelta();
}