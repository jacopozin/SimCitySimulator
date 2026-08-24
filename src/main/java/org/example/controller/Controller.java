package org.example.controller;

import org.example.view.ICityObserver;
import org.example.model.simulationEngine.ISimulationEngine;
import org.example.enums.ElementType;
import org.example.enums.PolicyType;
import org.example.exceptions.*;
import org.example.helpers.CellData;

import java.util.List;
import java.util.Objects;

public class Controller implements IController {

    private final ISimulationEngine engine;

    /**
     * Nel Bootstrap il SimulationEngine viene passato al costruttore del Controller (il controller dipende
     * dall'INTERFACCIA di SimulationEngine, non da una classe concreta, e questo diminuisce il coupling tra
     * Controller e Model)
     */
    public Controller(ISimulationEngine engine) {
        Objects.requireNonNull(engine, "engine must not be null");
        this.engine = engine;
    }

    @Override
    public void initialize() {
        engine.notifyObservers();
    }

    @Override
    public void advanceTick() {
        engine.advanceTick();
    }

    @Override
    public void placeElement(int x, int y, ElementType type) throws GameActionException {
        try {
            engine.placeElement(x, y, type);
        } catch (InvalidPositionException | CellAlreadyOccupiedException | InsufficientBudgetException e) {
            throw new GameActionException("Placement not possible: " + e.getMessage(), e);
        }
    }

    @Override
    public void switchPolicyTo(PolicyType type) {
        engine.switchPolicyTo(type);
    }

    @Override
    public void saveGame(String path) throws GameActionException {
        try {
            engine.save(path);
        } catch(SaveLoadException e) {
            throw new GameActionException("Saving game not possible: " + e.getMessage(), e);
        }
    }

    @Override
    public List<CellData> loadGame(String path) throws GameActionException {
        try {
            engine.load(path);
        } catch (SaveLoadException e) {
            throw new GameActionException("Loading game not possible: " + e.getMessage(), e);
        }
        return engine.getOccupiedCellsData();
    }

    @Override
    public void registerObserver(ICityObserver observer) {
        engine.registerObserver(observer);
    }

    @Override
    public void removeObserver(ICityObserver observer) {
        engine.removeObserver(observer);
    }
}
