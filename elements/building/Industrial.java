package org.example.elements.building;

import org.example.IndicatorType;
import org.example.elements.AbstractCityElement;
import org.example.effects.Effect;

import java.util.List;

public class Industrial extends AbstractCityElement.Building {

    // Sapere il numero di lavoratori non penso serva, potrebbe essere utile per un indicatore DISOCCUPAZIONE
    /**
     * Costruttore per un Building di tipo industriale
     * @param name nome dell'attivita' industriale, es.: Acciaieria
     * @param cost costo di costruzione del Building
     * @param workers numero di lavoratori
     */
    public Industrial(String name, float cost, int workers) {
        super(name, cost, List.of(
                //new Effect(IndicatorType.BUDGET, 200),
                //new Effect(IndicatorType.POLLUTION, 50)
        ), workers);
    }

    @Override
    public String getDescription() {
        return "Industrial building";
    }

    // Ritorna un numero quantificabile di inquinamento, preso dall'Effect del Building
    public float getPollutionDelta(){
        // Bisogna poter navigare la lista degli Effect in modo rapido: o usiamo una mappa, ma in tal caso non possiamo
        // avere Effect duplici (es.: 2 IndicatorType.POLLUTION nello stesso Building), o iteriamo sulla lista

        // Ma se abbiamo Effect duplici, in un metodo come questo dovremo ritornare una specie di somma.
        // es.: return effectPollution1 + effectPollution2
        // In tale maniera i singoli Effect, se hanno duplici, perdono identita' e vengono ritornati come un totale
        return 0;
    }
}
