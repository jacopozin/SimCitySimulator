package org.example.grid;

import org.example.grid.element.ICityElement;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grid {

    // DATA MEMBERS
    private final int width;
    private final int height;
    private final Cell[][] cells;

    //COSTRUTTORE (CREA UNA GRIGLIA width x height)
    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
        this.cells = new Cell[0][0];

        //populateGrid();
    }

    // Metodo per riempire la Grid di Cell quando viene creata?
    private void populateGrid(){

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

        // Ritorna una copia della matrice, non la vera matrice, ma dato che la matrice contiene Objects, stiamo
        // comunque passando le reference di quegli Object, lasciandoli vulnerabili. Idealmente creiamo copie di quegli
        // Objects, ma poi dovremmo anche prendere tale copie e scriverne i cambiamenti sugli Object originali
        return this.cells.clone();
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
        try{
            Cell cell = getCellAt(x, y);
        }catch (InvalidPositionException e){
            return false;
        }
        return true;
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