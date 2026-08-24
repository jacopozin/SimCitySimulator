package org.example.helpers;

import org.example.enums.ElementType;

/**
 * Classe helper/DTO passata al controller al momento del placement e del load di gioco (viene passata una lista
 * contenente tutte le celle piene della grid)
 */
public record CellData(int x, int y, ElementType type) { }
