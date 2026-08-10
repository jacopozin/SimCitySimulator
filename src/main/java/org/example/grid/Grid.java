package org.example.grid;

import org.example.grid.element.ICityElement;
import java.util.List;

public class Grid {

    private class InvalidPositionException extends Throwable { }
    private class CellAlreadyOccupiedException extends Throwable { }
    private class CellIsEmptyException extends Throwable { }

    // DATA MEMBERS
    private final int width;
    private final int height;
    private final Cell[][] cells;

    //COSTRUTTORE (CREA UNA GRIGLIA width x height)
    public Grid(int width, int height)
    {
        this.width = width;
        this.height = height;
        this.cells = new Cell[width][height];

        for(int x = 0; x < width; x ++)
        {
            for(int y = 0; y < height; y ++)
            {
                cells[x][y] = new Cell(x, y);
            }
        }
    }

    //===========================
    //METODI GETTER DIMENSIONI
    //===========================

    public int getWidth()
    {
        return width;
    }

    public int getHeight()
    {
        return height;
    }

    //==============================================
    //METODI DI ACCESSO AGLI ELEMENTI E ALLE CELLE
    //==============================================

    //RESTITUISCE LA CELLA ALLE COORDINATE (x,y) E LANCIA ECCEZIONE SE LE COORDINATE NON SONO VALIDE
    public Cell getCellAt(int x, int y) throws InvalidPositionException
    {
        //SISTEMARE
        return null;
    }
    // RESTITUISCE TUTTI GLI ELEMENTI DELLA GRIGLIA
    public List<ICityElement> getAllElements() {
        //SISTEMARE
        return null;
    }
    // RESTITUISCE TUTTE LE CELLE DELLA GRIGLIA
    public Cell[][] getAllCells() {
        //SISTEMARE
        return cells;
    }

    public Cell getCell(int x, int y)
    {
        return cells[x][y];
    }

    // RESTITUISCE LE CELLE ADIACENTI (DA DEFINIRE: N,S,W,E OPPURE ANCHE LE DIAGONALI?)
    public List<Cell> getAdjacentCells(int x, int y) throws InvalidPositionException {
        //SISTEMARE
        return null;
    }

    //======================
    //METODI DI VERIFICA
    //======================

    // RESTITUISCE true SE LE COORDINATE SONO VALIDE, ALTRIMENTI false
    public boolean isValidPosition(int x, int y) {
        //SISTEMARE
        return false;
    }
    // RESTITUISCE true SE LA CELLA È DISPONIBILE, ALTRIMENTI false (LANCIA ECCEZIONE SE LE COORDINATE NON SONO VALIDE)
    public boolean isCellAvailable(int x, int y) throws InvalidPositionException {
        //SISTEMARE
        return false;
    }

    // ==============================
    // METODI DI GESTIONE PLACEMENT
    // ==============================

    // POSIZIONA UN ELEMENTO NELLA CELLA ALLE COORDINATE (x,y)
    // LANCIA ECCEZIONE SE:
    // - LE COORDINATE SONO INVALIDE
    // - LA CELLA ALLE COORDINATE (x,y) È GIÀ OCCUPATA
    public void placeElement(int x, int y, ICityElement element) throws InvalidPositionException, CellAlreadyOccupiedException {

    }

    // RIMUOVE L'ELEMENTO DALLA CELLA ALLE COORDINATE (x,y)
    // LANCIA ECCEZIONE SE:
    // - LE COORDINATE SONO INVALIDE
    // - LA CELLA ALLE COORDINATE (x,y) È GIÀ VUOTA
    public ICityElement removeElement(int x, int y) throws InvalidPositionException, CellIsEmptyException {
        //SISTEMARE
        return null;
    }

    //============================
    //METODI DI UTILITY GLOBALE
    //============================

    //RIPORTA LA GRIGLIA ALLO STATO INIZIALE (DA CHIARIRE SE SERVE)
    public void reset()
    {

    }
}
