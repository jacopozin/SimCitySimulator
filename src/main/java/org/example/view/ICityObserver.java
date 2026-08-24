package org.example.view;

import org.example.helpers.CellData;
import org.example.helpers.Snapshot;

public interface ICityObserver {

    /**
     * Notifica il cambiamento delle variabili di stato della città. Tutti gli observer devono implementarlo
     */
    void update(Snapshot snapshot) ;

    /**
     * Notifica quale oggetto viene piazzato nella griglia. Solo alcuni observer devono implementarlo
     */
    default void onElementPlaced(CellData cell) {
        // L'implementazione di default prevede "no-operations"
    }

    /**
     * Notifica che è avvenuto (con successo) un "load". Solo alcuni observer devono implementarlo
     */
    default void onGameLoaded() {
        // L'implementazione di default prevede "no-operations"
    }
}
