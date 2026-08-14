package org.example.helpers;

import org.example.enums.ElementType;

// Classe helper/DTO passata al controller al momento del placement e del load di gioco
// (viene passata una lista contenente tutte le celle piene della grid)

public class CellData {

    private final int x;
    private final int y;
    private final ElementType type;

    public CellData(int x, int y, ElementType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public ElementType getType() {
        return this.type;
    }
}
