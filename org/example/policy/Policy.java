package policy;

import java.util.List;
import effects.Effect;

public abstract class Policy {

    // DATA MEMBERS
    private final String name;
    private boolean isActive;
    //private final List<Effect> effects;

    // COSTRUTTORE
    public Policy(String _name) {
        name = _name;
    }

    // ==============================
    // METODI GETTER
    // ==============================

    public String getName() {
        // SISTEMARE
        return null;
    }

    public boolean isActive() {
        return false;
    }

    public List<Effect> getEffects() {
        // SISTEMARE
        return null;
    }

    // ==============================
    // METODI DI ATTIVAZIONE
    // ==============================

    // ATTIVA LA POLICY (SE GIÀ ATTIVA, NON FA NULLA)
    public final void activate() {
    }

    // DISATTIVA LA POLICY (SE GIÀ INATTIVA, NON FA NULLA)
    public final void deactivate() {
    }

    // HOOK CHIAMATO UNA VOLTA QUANDO LA POLICY VIENE ATTIVATA
    // LE SOTTOCLASSI POSSONO SOVRASCRIVERLO PER LOGICA ONE-TIME
    protected void onActivate() {
    }

    // HOOK CHIAMATO UNA VOLTA QUANDO LA POLICY VIENE DISATTIVATA
    // LE SOTTOCLASSI POSSONO SOVRASCRIVERLO PER LOGICA DI CLEANUP
    protected void onDeactivate() {
    }

    // ==============================
    // METODO STRATEGY (DA IMPLEMENTARE NELLE SOTTOCLASSI)
    // ==============================

    // APPLICA GLI EFFETTI DELLA POLICY ALLO STATO DELLA CITTÀ PER UN TICK DI SIMULAZIONE
    // RICEVE UN CityContext (INTERFACCIA MINIMALE) INVECE DI CityState
    // PER MANTENERE IL MINIMO ACCOPPIAMENTO CON IL RESTO DEL DOMINIO
    //public abstract void apply(CityContext ctx);

    // ==============================
    // METODO DI UTILITY
    // ==============================

    // APPLICA TUTTI GLI EFFECT REGISTRATI AL CONTESTO
    // CHIAMATO DALLE SOTTOCLASSI DENTRO apply()
    //protected void applyAllEffects(CityContext ctx) {}
}
