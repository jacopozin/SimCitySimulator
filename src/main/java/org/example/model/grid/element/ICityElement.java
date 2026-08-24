package org.example.model.grid.element;

import org.example.enums.ElementType;

public interface ICityElement {

    /**
     * @return il TIPO del cityElement
     */
    ElementType getType();

    /**
     * @return una copia del COSTO DI COSTRUZIONE di questo cityElement
     */
    int getBaseCost();

    /**
     * @return i "residenti" del cityElement al momento del "placement"
     */
    int getBasePopulation();

    /**
     * @return l'INQUINAMENTO prodotto dal cityElement al momento del "placement"
     */
    int getBasePollution();

    /**
     * @return la FELICITÀ prodotta dal cityElement al momento del "placement"
     */
    int getBaseHappiness();

    /**
     * @return il GUADAGNO/SPESA del cityElement all'avanzare dei tick
     */
    int getBudgetDelta();

    /**
     * @return la variazione che il cityElement apporta alla POPOLAZIONE all'avanzare dei tick
     */
    int getPopulationDelta();

    /**
     * @return l'INQUINAMENTO che il cityElement produce/diminuisce all'avanzare dei tick
     */
    int getPollutionDelta();

    /**
     * @return la FELICITÀ che apporta il cityElement all'avanzare dei tick
     */
    int getHappinessDelta();
}