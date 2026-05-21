package org.example.Policy;

public class IndustrialPolicy extends Policy {

    private class CityContext extends Throwable {}
    // DELTA APPLICATI OGNI TICK
    // (private static final: i valori sono specifici di questa policy,
    //  non ha senso che la classe base li conosca)
    private static final float BUDGET_DELTA    = +15.0f;
    private static final float POLLUTION_DELTA = +12.0f;
    private static final float HAPPINESS_DELTA = -6.0f;

    // SOGLIA E SUSSIDIO DI EMERGENZA:
    // SE IL BUDGET SCENDE SOTTO QUESTA SOGLIA DOPO IL DELTA BASE,
    // VIENE APPLICATO UN SUSSIDIO AGGIUNTIVO PER EVITARE IL FALLIMENTO (SCRUM-21)
    private static final float BUDGET_THRESHOLD  = 20.0f;
    private static final float EMERGENCY_SUBSIDY = +20.0f;

    // COSTRUTTORE
    public IndustrialPolicy() {
        super("Industrial Policy");
    }

    // ==============================
    // METODO STRATEGY
    // ==============================

    // APPLICA GLI EFFETTI INDUSTRIALI PER UN TICK:
    // - AUMENTA IL BUDGET (ENTRATE INDUSTRIALI)
    // - AUMENTA L'INQUINAMENTO
    // - RIDUCE LA FELICITÀ
    // - SE IL BUDGET È ANCORA CRITICO (< SOGLIA), APPLICA SUSSIDIO DI EMERGENZA
    //@Override
    public void apply(CityContext ctx) {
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