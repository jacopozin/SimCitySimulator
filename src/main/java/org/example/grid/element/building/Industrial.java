package org.example.grid.element.building;

import org.example.grid.element.CityElement;

public class Industrial extends CityElement {

    // Sapere il numero di lavoratori non penso serva, potrebbe essere utile per un indicatore DISOCCUPAZIONE
    /**
     * Costruttore per un Building di tipo industriale
     * @param name nome dell'attivita' industriale, es.: Acciaieria
     * @param cost costo di costruzione del Building
     */
    public Industrial(String name, float cost, float budget, float population, float happiness, float pollution) {
        super(name, cost, budget, population, happiness, pollution);
    }

    @Override
    public String getDescription() {
        return "Industrial building";
    }
}
