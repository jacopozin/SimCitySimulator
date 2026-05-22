package org.example.policy;

import org.example.city.CityState;

public abstract class Policy {

    // DATA MEMBERS
    // (corrispondono esattamente al domain model: solo name)
    // isActive NON è un campo di Policy: chi gestisce quale policy è attiva
    // è City, che mantiene un riferimento all'unica Policy corrente (relazione "uses 1").
    // Questo è coerente con il SSD "Activate/Switch Policy", dove è il sistema
    // a fare setInitialPolicy() e switchActivePolicy(), non la policy stessa.
    private final String name;

    // COSTRUTTORE
    public Policy(String name) {
        this.name = name;
    }

    // ==============================
    // METODI GETTER
    // ==============================

    public String getName() {
        return name;
    }

    // ==============================
    // METODO STRATEGY (DA IMPLEMENTARE NELLE SOTTOCLASSI)
    // ==============================

    // APPLICA GLI EFFETTI DELLA POLICY ALLO STATO DELLA CITTÀ PER UN TICK DI SIMULAZIONE
    // CHIAMATO DAL SISTEMA OGNI TICK (vedi SSD - Advance Simulation Tick: applyActivePolicy())
    public abstract void apply(CityState state);

}