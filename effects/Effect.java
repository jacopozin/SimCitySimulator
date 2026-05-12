package org.example.effects;

import org.example.IndicatorType;

/**
 * Classe (istanziabile) record: sottintende un semplice costruttore con metodi getter
 * @param indicator uno degli indicatori globali, specificati dalla classe {@link IndicatorType}
 * @param delta generico numero associato all'indicatore
 */
public record Effect(IndicatorType indicator, float delta) {
    // Creare una o piu' istanze di Effect per ciascun Building
    // es.: un Building Commercial ha la propria instanza di Effect con IndicatorType.BUDGET e con uno specifico delta, cosi' da avere edifici unici con effetti unici
}
