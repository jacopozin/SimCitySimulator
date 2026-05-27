package org.example.grid.element.building;

import org.example.grid.element.CityElement;

public class Residential extends CityElement {

    // Nome della casa potrebbe essere generato automaticamente, es.: nome Road + numero civico. In tal caso serve avere
    // una lista di Building per ciascuna Road, ma se la Road occupa una singola cella, serve un approccio diverso
    /**
     * Costruttore per un Building di tipo residenziale
     * @param cost costo di costruzione del Building
     * @param residents numero di abitanti
     */
    public Residential(float cost, int residents, float budget, float population, float happiness, float pollution) {
        super("Residential", cost, residents, budget, population, happiness, pollution);
    }

    @Override
    public String getDescription() {
        return "Residential element";
    }
}
