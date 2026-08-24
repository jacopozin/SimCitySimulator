package org.example.controller;

import org.example.view.ICityObserver;
import org.example.enums.ElementType;
import org.example.enums.PolicyType;
import org.example.exceptions.GameActionException;
import org.example.helpers.CellData;

import java.util.List;

// NOTA: le NullPointerExceptions non vengono gestite neanche qui. Rappresentano infatti bug che non
// dipendono dal giocatore, per cui è giusto farle propagare.
public interface IController {

    /**
     * Chiamato nel BOOTSTRAP appena tutti gli observer si registrano affinchè vengano inizializzati con lo stato
     * iniziale della simulazione
     */
    void initialize();

    /**
     * Riferisce al model che la View richiede di avanzare il tick
     */
    void advanceTick();

    /**
     * Riferisce al model la richiesta di placement della View
     * @throws GameActionException se ci sono problemi nel placement
     */
    void placeElement(int x, int y, ElementType type) throws GameActionException;

    /**
     * Riferisce al model la richiesta di cambiare policy della View
     */
    void switchPolicyTo(PolicyType type);

    /**
     * Riferisce al model la richiesta di saving della View
     * @throws GameActionException
     */
    void saveGame(String path) throws GameActionException;

    /**
     * Riferisce al model la richiesta di loading della View
     * @return le celle che occupano la griglia della nuova City
     * @throws GameActionException
     */
    List<CellData> loadGame(String path) throws GameActionException;

    // Questi due metodi non fanno altro che chiamare i due metodi di SimulationEngine
    // in quanto è lui il "notifier". Tuttavia far interagire gli observers col Controller invece
    // che direttamente col notifier per quanto riguarda l'iscrizione/rimozione aumenta il decoupling
    // tra Model e View

    void registerObserver(ICityObserver observer);

    void removeObserver(ICityObserver observer);
}
