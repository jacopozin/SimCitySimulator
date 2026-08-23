package org.example.view;

import org.example.helpers.CellData;
import org.example.helpers.Snapshot;

public interface ICityObserver {

    // Metodo che TUTTI gli observers devono implementare. Notifica il cambiamento delle variabili di stato della città
    void update(Snapshot snapshot) ;

    // Metodo che ALCUNI observers implementano. Notifica quale oggetto viene piazzato nella griglia
    default void onElementPlaced(CellData cell) {
        // l'implementazione di default prevede "no-operations"
    }

    // Metodo che ALCUNI observers implementano. Notifica che è avvenuto (con successo) un "load"
    default void onGameLoaded() {
        // l'implementazione di default prevede "no-operations"
    }
}
