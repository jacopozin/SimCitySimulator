package org.example.model.grid;

import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.model.grid.element.ICityElement;

import java.util.Objects;

public class Cell {

    private final int x ;
    private final int y ;
    private ICityElement element;

    /**
     * Crea una cella vuota di coordinate x, y
     */
    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
        emptyElement();
    }

    public int getX() {
        return this.x;
    }

    public int getY(){
        return this.y;
    }

    /**
     * @return il CityElement dentro la cella. Se è vuota ritorna "null"
     */
    public ICityElement getElement() {
        return this.element;
    }

    /**
     * @return true se la cella è VUOTA, false altrimenti
     */
    public boolean isEmpty() {
        return this.element == null;
    }

    /**
     * Assegna un CityElement alla cella
     * @param element se come cella input è passato null, viene lanciata un'eccezzione (unchecked)
     * @throws CellAlreadyOccupiedException se la cella contiene già un elemento
     */
    public void setElement(ICityElement element) throws CellAlreadyOccupiedException {
        Objects.requireNonNull(element, "element must not be null");
        if(!this.isEmpty()) throw new CellAlreadyOccupiedException();
        else this.element = element;
    }

    // NON AVENDO IMPLEMENTATO IL SISTEMA DI RIMOZIONE, NON HA SENSO TENERLO

    // RIMUOVE IL CityElement ASSOCIATO ALLA CELLA (SE LA CELLA È VUOTA, LANCIA UN'ECCEZIONE)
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