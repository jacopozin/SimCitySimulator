package org.example.policy;

import org.example.city.CityState;

public class EnvironmentalPolicy extends Policy {

    // DELTA APPLICATI OGNI TICK
    // (private static final: i valori sono specifici di questa policy,
    //  non ha senso che la classe base li conosca)
    private static final float POLLUTION_DELTA = -10.0f;
    private static final float HAPPINESS_DELTA = +5.0f;
    private static final float BUDGET_DELTA    = -8.0f;

    // SOGLIA E DELTA DI EMERGENZA:
    // SE L'INQUINAMENTO SUPERA QUESTA SOGLIA DOPO IL DELTA BASE,
    // VIENE APPLICATA UNA RIDUZIONE AGGIUNTIVA (SCRUM-21)
    private static final float POLLUTION_THRESHOLD = 70.0f;
    private static final float EMERGENCY_DELTA     = -10.0f;

    // COSTRUTTORE
    public EnvironmentalPolicy() {
        super("Environmental Policy");
    }

    // ==============================
    // METODO STRATEGY
    // ==============================

    // APPLICA GLI EFFETTI AMBIENTALI PER UN TICK:
    // - RIDUCE L'INQUINAMENTO
    // - AUMENTA LA FELICITÀ
    // - RIDUCE IL BUDGET (COSTO DEI SUSSIDI VERDI)
    // - SE L'INQUINAMENTO È ANCORA CRITICO (> SOGLIA), APPLICA RIDUZIONE AGGIUNTIVA
    @Override
    public void apply(CityState state) {

    }

    // ==============================
    // HOOK DI CICLO DI VITA
    // ==============================

    @Override
    protected void onActivate() {
    }

    @Override
    protected void onDeactivate() {
    }
}
