package org.example.model.simulationEngine;

import org.example.enums.ElementType;
import org.example.enums.PolicyType;
import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.exceptions.InsufficientBudgetException;
import org.example.exceptions.InvalidPositionException;
import org.example.exceptions.SaveLoadException;
import org.example.helpers.CellData;
import org.example.helpers.Snapshot;
import org.example.view.ICityObserver;

import java.util.List;

public interface ISimulationEngine {

    void advanceTick();

    void placeElement(
            int x,
            int y,
            ElementType type
    ) throws InvalidPositionException,
            CellAlreadyOccupiedException,
            InsufficientBudgetException;

    void switchPolicyTo(PolicyType type);

    Snapshot getSnapshot();

    List<CellData> getOccupiedCellsData();

    void notifyObservers();

    void registerObserver(ICityObserver observer);

    void removeObserver(ICityObserver observer);

    void save(String path) throws SaveLoadException;

    void load(String path) throws SaveLoadException;
}