package org.example.city;

//import grid_and_cell.Grid;
//import java.sql.ClientInfoStatus;
//import java.util.ArrayList;
//import java.util.List;
//import policy.Policy;

import org.example.policy.Policy;

public class CityClass
{
    private static CityState city_state;
    //private static Grid grid;
    private Policy active_policy; // "uses 1": una sola policy attiva alla volta

    public CityClass()
    {
        System.out.println("CityClass initialized");

        city_state = new CityState();
        //grid = new Grid(20, 20);
        this.active_policy = null; // nessuna policy attiva all'inizio
    }

    // ==============================
    // METODI DI GESTIONE POLICY
    // (coerenti con il SSD "Activate / Switch Policy")
    // ==============================

    // CHIAMATO LA PRIMA VOLTA (nessuna policy ancora attiva)
    public void setInitialPolicy(Policy policy)
    {
        this.active_policy = policy;
    }

    // CHIAMATO QUANDO L'UTENTE VUOLE CAMBIARE POLICY
    // Sostituisce il riferimento — è esattamente lo Strategy Pattern:
    // si cambia comportamento swappando l'oggetto, senza toccare altro codice.
    public void switchActivePolicy(Policy policy)
    {
        this.active_policy = policy;
    }

    // ==============================
    // METODI DI SIMULAZIONE
    // (coerenti con il SSD "Advance Simulation Tick")
    // ==============================

    // APPLICA LA POLICY ATTIVA ALLO STATO DELLA CITTÀ PER UN TICK
    // City non sa se sta applicando EnvironmentalPolicy o IndustrialPolicy:
    // chiama solo apply() e il polimorfismo fa il resto.
    public void applyActivePolicy()
    {
        if (active_policy != null)
        {
            active_policy.apply(city_state);
        }
    }
}
