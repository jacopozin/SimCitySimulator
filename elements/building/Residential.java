package org.example.elements.building;

import org.example.IndicatorType;
import org.example.elements.AbstractCityElement;
import org.example.effects.Effect;

import java.util.List;

public class Residential extends AbstractCityElement.Building {

    // Nome della casa potrebbe essere generato automaticamente, es.: nome Road + numero civico. In tal caso serve avere
    // una lista di Building per ciascuna Road, ma se la Road occupa una singola cella, serve un approccio diverso
    /**
     * Costruttore per un Building di tipo residenziale
     * @param cost costo di costruzione del Building
     * @param residents numero di abitanti
     */
    public Residential(float cost, int residents) {
        super("Residential", cost, List.of(
                //new Effect(IndicatorType.BUDGET, 50),
                //new Effect(IndicatorType.HAPPINESS, 100)
        ), residents);
    }

    @Override
    public String getDescription() {
        return "Residential element";
    }
}
