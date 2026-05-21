package org.example.grid_and_cell.elements.building;

public class Residential extends Building {

    // Nome della casa potrebbe essere generato automaticamente, es.: nome Road + numero civico. In tal caso serve avere
    // una lista di Building per ciascuna Road, ma se la Road occupa una singola cella, serve un approccio diverso
    /**
     * Costruttore per un Building di tipo residenziale
     * @param cost costo di costruzione del Building
     * @param residents numero di abitanti
     */
    public Residential(float cost, int residents) {
        super("Residential", cost, residents);
    }

    @Override
    public String getDescription() {
        return "Residential element";
    }
}
