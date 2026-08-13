package org.example.helpers;

import org.example.enums.PolicyType;

import java.util.List;

// Classe helper/DTO che rappresenta la versione serializzabile di tutta la City. Contiene tutte le informazioni
// necessarie alla creazione di una City.

public class GameSaveDTO {

    private final int width;
    private final int height;
    private final CityStateDTO cityState;
    private final PolicyType activePolicyType;
    private final List<CellDTO> occupiedCells;

    public GameSaveDTO(int width, int height, CityStateDTO cityState,
                       PolicyType activePolicyType, List<CellDTO> occupiedCells) {

        this.width = width;
        this.height = height;
        this.cityState = cityState;
        this.activePolicyType = activePolicyType;
        this.occupiedCells = occupiedCells;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public CityStateDTO getCityState() {
        return this.cityState;
    }

    public PolicyType getActivePolicyType() {
        return this.activePolicyType;
    }

    public List<CellDTO> getOccupiedCells() {
        return this.occupiedCells;
    }
}
