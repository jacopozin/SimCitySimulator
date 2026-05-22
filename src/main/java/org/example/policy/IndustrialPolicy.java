package org.example.policy;

import org.example.city.CityState;

public class IndustrialPolicy extends Policy {

    // DELTA APPLICATI OGNI TICK
    // (private static final: i valori sono specifici di questa policy,
    //  non ha senso che la classe base li conosca)
    private static final long  CAPITAL_DELTA   = +15L;
    private static final float POLLUTION_DELTA = +12.0f;
    private static final float HAPPINESS_DELTA = -6.0f;

    // SOGLIA E SUSSIDIO DI EMERGENZA:
    // SE IL CAPITALE SCENDE SOTTO QUESTA SOGLIA DOPO IL DELTA BASE,
    // VIENE APPLICATO UN SUSSIDIO AGGIUNTIVO PER EVITARE IL FALLIMENTO (SCRUM-21)
    private static final long CAPITAL_THRESHOLD = 20L;
    private static final long EMERGENCY_SUBSIDY = +20L;

    // COSTRUTTORE
    public IndustrialPolicy() {
        super("Industrial Policy");
    }

    // ==============================
    // METODO STRATEGY
    // ==============================

    // APPLICA GLI EFFETTI INDUSTRIALI PER UN TICK:
    // - AUMENTA IL CAPITALE (ENTRATE INDUSTRIALI)
    // - AUMENTA L'INQUINAMENTO
    // - RIDUCE LA FELICITÀ
    // - SE IL CAPITALE È ANCORA CRITICO (< SOGLIA), APPLICA SUSSIDIO DI EMERGENZA
    @Override
    public void apply(CityState state) {
        state.modifyCapital(CAPITAL_DELTA);
        state.ModifyPollution(POLLUTION_DELTA);
        state.modifyHappiness(HAPPINESS_DELTA);

        // REGOLA DI EMERGENZA: se il capitale è ancora sotto la soglia critica
        // dopo il delta base, viene applicato un sussidio straordinario.
        // Evita il fallimento della città (SCRUM-21)
        if (state.getCapital() < CAPITAL_THRESHOLD) {
            state.modifyCapital(EMERGENCY_SUBSIDY);
        }
    }
}