package org.example.model.grid;

import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.model.grid.element.ICityElement;

import java.util.Objects;

public class Cell {

    private final int x ;
    private final int y ;
    private ICityElement element;

    //COSTRUTTORE (CREA UNA CELLA VUOTA DI COORDINATE x,y)
    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
        emptyElement();
    }

    //=======================================
    //METODI GETTER (COORDINATE ED ELEMENTO)
    //=======================================

    public int getX() {
        return this.x;
    }

    public int getY(){
        return this.y;
    }

    // Ritorna il CityElement dentro la cella. Se è vuota ritorna "null".
    public ICityElement getElement() {
        return this.element;
    }

    //=====================
    //METODO DI VERIFICA
    //=====================

    //RESTITUISCE true SE LA CELLA È VUOTA, false ALTRIMENTI
    public boolean isEmpty() {
        return this.element == null;
    }

    //==============================================
    //METODI DI GESTIONE DEL CONTENUTO DELLA CELLA
    //==============================================

    //ASSEGNA UN CityElement ALLA CELLA (SE LA CELLA CONTIENE GIÀ UN ELEMENTO, LANCIA UN'ECCEZIONE)
    //SE ALLA CELLA VIENE PASSATO null LANCIA UN'ECCEZIONE (unchecked)
    public void setElement(ICityElement element) throws CellAlreadyOccupiedException {
        Objects.requireNonNull(element, "element must not be null");
        if(!this.isEmpty()) throw new CellAlreadyOccupiedException();
        else this.element = element;
    }

    /*CODICE MORTO: NON AVENDO IMPLEMENTATO IL SISTEMA DI RIMOZIONE, NON HA SENSO TENERLO*/

    //RIMUOVE IL CityElement ASSOCIATO ALLA CELLA (SE LA CELLA È VUOTA, LANCIA UN'ECCEZIONE)
    /*public ICityElement removeElement() throws CellIsEmptyException {
        if(this.isEmpty()) throw new CellIsEmptyException();
        ICityElement old = this.element;
        emptyElement();
        return old;
    }*/

    private void emptyElement(){
        this.element = null;
    }
}