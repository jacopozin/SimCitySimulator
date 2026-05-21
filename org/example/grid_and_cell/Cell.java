package grid_and_cell;

import grid_and_cell.elements.AbstractCityElement;

public class Cell {

    private class CellAlreadyOccupiedException extends Throwable {}
    private class CellIsEmptyException extends Throwable {}

    //DATA MEMBERS
    private final int x;
    private final int y;
    private AbstractCityElement element ;

    //COSTRUTTORE (CREA UNA CELLA VUOTA DI COORDINATE x,y)
    public Cell(int _x, int _y)
    {
        x = _x;
        y = _y;
    }

    //=======================================
    //METODI GETTER (COORDINATE ED ELEMENTO)
    //=======================================

    public int getX() {
        // SISTEMARE
        return 0;
    }
    public int getY(){
        // SISTEMARE
        return 0;
    }
    //NOTA: SE LA CELLA È VUOTA RESTITUISCE NULL
    public AbstractCityElement getElement() {
        // SISTEMARE
        return null;
    }

    //=====================
    //METODO DI VERIFICA
    //=====================

    //RESTITUISCE true SE LA CELLA È VUOTA, false ALTRIMENTI
    public boolean isEmpty() {
        // SISTEMARE
        return false;
    }

    //==============================================
    //METODI DI GESTIONE DEL CONTENUTO DELLA CELLA
    //==============================================

    //ASSEGNA UN CityElement ALLA CELLA (SE LA CELLA CONTIENE GIÀ UN ELEMENTO, LANCIA UN'ECCEZIONE)
    public void setElement(AbstractCityElement element) throws CellAlreadyOccupiedException {

    }
    //RIMUOVE IL CityElement ASSOCIATO ALLA CELLA (SE LA CELLA È VUOTA, LANCIA UN'ECCEZIONE)
    public AbstractCityElement removeElement() throws CellIsEmptyException {
        // SISTEMARE
        return null;
    }
}
