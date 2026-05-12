package org.example.elements.building;

import org.example.IndicatorType;
import org.example.elements.AbstractCityElement;
import org.example.effects.Effect;

import java.util.List;

public class Commercial extends AbstractCityElement.Building {

    // Sapere il numero di dipendenti non penso serva, potrebbe essere utile per un indicatore DISOCCUPAZIONE
    /**
     * Costruttore per un Building di tipo commerciale
     * @param name nome dell'attivita' commerciale, es.: Fioreria
     * @param cost costo di costruzione del Building
     * @param employees numero di dipendenti
     */
    public Commercial(String name, float cost, int employees) {
        super(name, cost, List.of(
                //new Effect(IndicatorType.BUDGET, 100),
                //new Effect(IndicatorType.HAPPINESS, 50)
        ), employees);
    }

    @Override
    public String getDescription() {
        return "Commercial building";
    }
}
