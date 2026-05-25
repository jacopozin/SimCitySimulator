package org.example.grid;

import org.example.grid.element.Empty;
import org.example.grid.element.ICityElement;

public class Cell {

    private final int x ;
    private final int y ;
    private ICityElement element = Empty.EMPTY;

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

    public int getY(){
        return this.y;
    }

    // Se la cella e' vuota, conviene ritornare null? O sarebbe meglio dare un Building/Element considerato "vuoto"?
    public ICityElement getElement() {
        return this.element;
    }

    //=====================
    //METODO DI VERIFICA
    //=====================

    //RESTITUISCE true SE LA CELLA È VUOTA, false ALTRIMENTI
    public boolean isEmpty() {
        return this.element instanceof Empty;
    }

    //==============================================
    //METODI DI GESTIONE DEL CONTENUTO DELLA CELLA
    //==============================================

    //ASSEGNA UN CityElement ALLA CELLA (SE LA CELLA CONTIENE GIÀ UN ELEMENTO, LANCIA UN'ECCEZIONE)
    public void setElement(ICityElement element) throws CellAlreadyOccupiedException, IllegalArgumentException {
        if(element == null) throw new IllegalArgumentException();
        else if(!this.isEmpty()) throw new CellAlreadyOccupiedException();
        else this.element = element;
    }

    //RIMUOVE IL CityElement ASSOCIATO ALLA CELLA (SE LA CELLA È VUOTA, LANCIA UN'ECCEZIONE)
    public ICityElement removeElement() throws CellIsEmptyException {
        if(this.isEmpty()) throw new CellIsEmptyException();
        ICityElement old = this.element;
        this.element = Empty.EMPTY;
        return old;
    }

    //public boolean validateElement()
}