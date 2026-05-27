package org.example.grid.element.building;

import org.example.grid.element.CityElement;

public class Commercial extends CityElement {

    // Sapere il numero di dipendenti non penso serva, potrebbe essere utile per un indicatore DISOCCUPAZIONE
    /**
     * Costruttore per un Building di tipo commerciale
     * @param name nome dell'attivita' commerciale, es.: Fioreria
     * @param cost costo di costruzione del Building
     */
    public Commercial(String name, float cost, float budget, float population, float happiness, float pollution) {
        super(name, cost, budget, population, happiness, pollution);
    }

    @Override
    public String getDescription() {
        return "Commercial building";
    }
}
