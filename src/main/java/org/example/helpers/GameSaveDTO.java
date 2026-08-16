package org.example.helpers;

import org.example.enums.PolicyType;

import java.util.List;

// Classe helper/DTO che rappresenta la versione serializzabile di tutta la City. Contiene tutte le informazioni
// necessarie alla creazione di una City.

public record GameSaveDTO(int width, int height, CityStateDTO cityState,
                         PolicyType activePolicyType, List<CellDTO> occupiedCells) { }
