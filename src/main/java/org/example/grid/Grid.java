/*NOTA: se volessimo implementare un sistema di incremento dei tick automatico
* (ad esempio dopo X secondi), allora bisognerebbe mettere come "synchronized" tutti
* i metodi di lettura e scrittura della grid (tranne populateGrid(), getWidth(), getHeight(),
* isValidPosition() e isCellAvailable())*/
package org.example.grid;

import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.exceptions.InvalidPositionException;
import org.example.grid.element.ICityElement;

import java.util.*;

public class Grid {

    // DATA MEMBERS
    private final int width;
    private final int height;
    private final Cell[][] cells;

    //COSTRUTTORE (CREA UNA GRIGLIA width x height)
    public Grid(int width, int height) {
        // Lancia eccezione (unchecked) qualora le dimensioni fossero invalide
        if (width <= 0 || height <= 0)
            throw new IllegalArgumentException();

        this.width = width;
        this.height = height;
        this.cells = new Cell[width][height];

        populateGrid();
    }

    // Metodo per riempire la Grid di Cell nuove
    private void populateGrid(){
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++)
                this.cells[i][j] = new Cell(i, j);
        }
    }

    //===========================
    //METODI GETTER DIMENSIONI
    //===========================

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    //==============================================
    //METODI DI ACCESSO AGLI ELEMENTI E ALLE CELLE
    //==============================================

    //RESTITUISCE LA CELLA ALLE COORDINATE (x,y) E LANCIA ECCEZIONE SE LE COORDINATE NON SONO VALIDE
    public Cell getCellAt(int x, int y) throws InvalidPositionException {
        if (!this.isValidPosition(x, y)) throw new InvalidPositionException();
        return this.cells[x][y];
    }

    // RESTITUISCE TUTTI GLI ELEMENTI DELLA GRIGLIA
    public List<ICityElement> getAllElements() {
        List<ICityElement> result = new ArrayList<>();
        for (Cell cell : this.getAllCells()) {

            // La risultante List puo' essere piu' corta dell'effettiva lunghezza della matrice
            if(!cell.isEmpty()) result.add(cell.getElement());
        }
        return result;
    }

    // RESTITUISCE TUTTE LE CELLE DELLA GRIGLIA
    public List<Cell> getAllCells() {
        List<Cell> result = new ArrayList<>();
        for (int i = 0 ; i < this.width ; i++) {
            for (int j = 0 ; j < this.height ; j++)
                result.add(this.cells[i][j]);
        }
        return result;
    }

    //RESTITUISCE LE CELLE NON VUOTE DELLA GRID (METODO PENSATO PER LA SERIALIZZAZIONE)
    public List<Cell> getOccupiedCells() {
        List<Cell> result = new ArrayList<>();
        for (Cell cell : this.getAllCells()) {
            if(!cell.isEmpty()) result.add(cell);
        }
        return result;
    }

    public List<ICityElement> getNearbyElements(int x, int y) throws InvalidPositionException {
        List<ICityElement> result = new ArrayList<>();
        for (Cell cell : this.getNearbyCells(x, y))
            if (!cell.isEmpty()) result.add(cell.getElement());
        return result;
    }

    // RESTITUISCE LE CELLE ADIACENTI (DA DEFINIRE: N,S,W,E OPPURE ANCHE LE DIAGONALI?)
    public List<Cell> getNearbyCells(int x, int y) throws InvalidPositionException {
        if (!this.isValidPosition(x, y)) throw new InvalidPositionException();
        List<Cell> result = new ArrayList<>();

        for (int dx = -1 ; dx <= 1 ; dx++) {
            for (int dy = -1 ; dy <= 1 ; dy++) {
                if (!(dx == 0 && dy == 0) && this.isValidPosition(x + dx, y + dy))
                    result.add(this.cells[x + dx][y + dy]);
            }
        }

        return result;
    }

    //======================
    //METODI DI VERIFICA
    //======================

    // RESTITUISCE true SE LE COORDINATE SONO VALIDE, ALTRIMENTI false
    public boolean isValidPosition(int x, int y) {
        return (x >= 0 && x < this.width && y >= 0 && y < this.height);
    }

    // RESTITUISCE true SE LA CELLA È DISPONIBILE, ALTRIMENTI false (LANCIA ECCEZIONE SE LE COORDINATE NON SONO VALIDE)
    public boolean isCellAvailable(int x, int y) throws InvalidPositionException {
        return this.getCellAt(x, y).isEmpty();
    }

    // ==============================
    // METODI DI GESTIONE PLACEMENT
    // ==============================

    // POSIZIONA UN ELEMENTO NELLA CELLA ALLE COORDINATE (x,y)
    // LANCIA ECCEZIONE SE:
    // - LE COORDINATE SONO INVALIDE
    // - LA CELLA ALLE COORDINATE (x,y) È GIÀ OCCUPATA
    public void placeElement(int x, int y, ICityElement element) throws InvalidPositionException, CellAlreadyOccupiedException {
        if (!this.isValidPosition(x, y)) throw new InvalidPositionException();
        this.getCellAt(x, y).setElement(element);
    }

    /*CODICE MORTO, STESSO RAGIONAMENTO DI removeElement() DI Cell*/
    // RIMUOVE L'ELEMENTO DALLA CELLA ALLE COORDINATE (x,y)
    // LANCIA ECCEZIONE SE:
    // - LE COORDINATE SONO INVALIDE
    // - LA CELLA ALLE COORDINATE (x,y) È GIÀ VUOTA
    /*public ICityElement removeElement(int x, int y) throws InvalidPositionException, CellIsEmptyException {
        if (!this.isValidPosition(x, y)) throw new InvalidPositionException();
        try {
            return this.getCellAt(x, y).removeElement();
        }
        catch (CellIsEmptyException e) {
            throw new CellIsEmptyException();
        }
    }*/

    //============================
    //METODI DI UTILITY GLOBALE
    //============================

    //RIPORTA LA GRIGLIA ALLO STATO INIZIALE (DA CHIARIRE SE SERVE)
    public void reset() {
        populateGrid();
    }
}