package org.example.grid;

import org.example.grid.element.ICityElement;

public class Cell {

    public static class CellAlreadyOccupiedException extends Exception {}
    public static class CellIsEmptyException extends Exception {}

    //DATA MEMBERS
    private final int x ;
    private final int y ;
    private ICityElement element ;

    //COSTRUTTORE (CREA UNA CELLA VUOTA DI COORDINATE x,y)
    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }

    //=======================================
    //METODI GETTER (COORDINATE ED ELEMENTO)
    //=======================================

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    //NOTA: SE LA CELLA È VUOTA RESTITUISCE NULL
    public ICityElement getElement() {
        return this.element;
    }

    //=====================
    //METODO DI VERIFICA
    //=====================

    //RESTITUISCE true SE LA CELLA È VUOTA, false ALTRIMENTI
    public boolean isEmpty() {
        return this.getElement() == null;
    }

    //==============================================
    //METODI DI GESTIONE DEL CONTENUTO DELLA CELLA
    //==============================================

    //ASSEGNA UN CityElement ALLA CELLA (SE LA CELLA CONTIENE GIÀ UN ELEMENTO, LANCIA UN'ECCEZIONE)
    public void setElement(ICityElement element) throws CellAlreadyOccupiedException {
        if (!this.isEmpty()) throw new CellAlreadyOccupiedException();
        this.element = element;
    }

    //RIMUOVE IL CityElement ASSOCIATO ALLA CELLA (SE LA CELLA È VUOTA, LANCIA UN'ECCEZIONE)
    public ICityElement removeElement() throws CellIsEmptyException {
        if (this.isEmpty()) throw new CellIsEmptyException();
        ICityElement removed = this.getElement();
        this.element = null;
        return removed;
    }
}