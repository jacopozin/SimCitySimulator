package org.example.grid;

<<<<<<< HEAD:src/main/java/org/example/grid/Cell.java
import org.example.grid.element.ICityElement;
=======
import grid_and_cell.elements.AbstractCityElement;
>>>>>>> main:org/example/grid_and_cell/Cell.java

public class Cell {

    private class CellAlreadyOccupiedException extends Throwable {}
    private class CellIsEmptyException extends Throwable {}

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
        //SISTEMARE
        return 0;
    }

    public int getY(){
        //SISTEMARE
        return 0;
    }

    //NOTA: SE LA CELLA È VUOTA RESTITUISCE NULL
    public ICityElement getElement() {
        //SISTEMARE
        return null;
    }

    //=====================
    //METODO DI VERIFICA
    //=====================

    //RESTITUISCE true SE LA CELLA È VUOTA, false ALTRIMENTI
    public boolean isEmpty() {
        //SISTEMARE
        return true;
    }

    //==============================================
    //METODI DI GESTIONE DEL CONTENUTO DELLA CELLA
    //==============================================

    //ASSEGNA UN CityElement ALLA CELLA (SE LA CELLA CONTIENE GIÀ UN ELEMENTO, LANCIA UN'ECCEZIONE)
    public void setElement(ICityElement element) throws CellAlreadyOccupiedException {

    }

    //RIMUOVE IL CityElement ASSOCIATO ALLA CELLA (SE LA CELLA È VUOTA, LANCIA UN'ECCEZIONE)
    public ICityElement removeElement() throws CellIsEmptyException {
        //SISTEMARE
        return null;
    }
}