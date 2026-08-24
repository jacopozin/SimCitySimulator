package org.example.helpers;

import org.example.enums.ElementType;

/**
 * Classe helper/DTO identica a "CellData", utilizzata per seguire il principio di Single Responsability. CellDTO si
 * occupa della serializzazione delle celle di Grid, mentre CellData si occupa della condivisione della cella durante il
 * load (canale Model --> Controller --> View) e il placement (canale Model --> View)
 */
public record CellDTO(int x, int y, ElementType type) { }
