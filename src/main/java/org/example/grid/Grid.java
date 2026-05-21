package org.example.grid;

import org.example.grid.element.ICityElement;

import java.util.List;
<<<<<<< HEAD:src/main/java/org/example/grid/Grid.java
=======
import grid_and_cell.elements.AbstractCityElement;
>>>>>>> main:org/example/grid_and_cell/Grid.java

public class Grid {

    private class InvalidPositionException extends Throwable { }
    private class CellAlreadyOccupiedException extends Throwable { }
    private class CellIsEmptyException extends Throwable { }

    // DATA MEMBERS
    private final int width;
    private final int height;
    private final Cell[][] cells;

    //COSTRUTTORE (CREA UNA GRIGLIA width x height)
<<<<<<< HEAD:src/main/java/org/example/grid/Grid.java
    public Grid(int width, int height) {
        //SISTEMARE
        this.width = width;
        this.height = height;
        this.cells = new Cell[0][0];
=======
    public Grid(int _width, int _height)
    {
        System.out.println("Grid initialized");

        // SISTEMARE
        width = _width;
        height = _height;
        cells = new Cell[0][0];
>>>>>>> main:org/example/grid_and_cell/Grid.java
    }

    //===========================
    //METODI GETTER DIMENSIONI
    //===========================

    public int getWidth() {
        //SISTEMARE
        return 0;
    }
    public int getHeight() {
        //SISTEMARE
        return 0;
    }

    //==============================================
    //METODI DI ACCESSO AGLI ELEMENTI E ALLE CELLE
    //==============================================

    //RESTITUISCE LA CELLA ALLE COORDINATE (x,y) E LANCIA ECCEZIONE SE LE COORDINATE NON SONO VALIDE
    public Cell getCellAt(int x, int y) throws InvalidPositionException {
        //SISTEMARE
        return null;
    }
    // RESTITUISCE TUTTI GLI ELEMENTI DELLA GRIGLIA
    public List<ICityElement> getAllElements() {
        //SISTEMARE
        return null;
    }
    // RESTITUISCE TUTTE LE CELLE DELLA GRIGLIA
    public List<Cell> getAllCells() {
        //SISTEMARE
        return null;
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
    public void reset() {

    }
}