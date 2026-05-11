import java.util.List;

public class Grid {

    // DATA MEMBERS
    private final int width;
    private final int height;
    private final Cell[][] cells;

    //COSTRUTTORE (CREA UNA GRIGLIA width x height)
    public Grid(int width, int height) {

    }

    //===========================
    //METODI GETTER DIMENSIONI
    //===========================

    public int getWidth() {

    }
    public int getHeight() {

    }

    //==============================================
    //METODI DI ACCESSO AGLI ELEMENTI E ALLE CELLE
    //==============================================

    //RESTITUISCE LA CELLA ALLE COORDINATE (x,y) E LANCIA ECCEZIONE SE LE COORDINATE NON SONO VALIDE
    public Cell getCellAt(int x, int y) throws InvalidPositionException {

    }
    // RESTITUISCE TUTTI GLI ELEMENTI DELLA GRIGLIA
    public List<CityElement> getAllElements() {

    }
    // RESTITUISCE TUTTE LE CELLE DELLA GRIGLIA
    public List<Cell> getAllCells() {

    }
    // RESTITUISCE LE CELLE ADIACENTI (DA DEFINIRE: N,S,W,E OPPURE ANCHE LE DIAGONALI?)
    public List<Cell> getAdjacentCells(int x, int y) throws InvalidPositionException {

    }

    //======================
    //METODI DI VERIFICA
    //======================

    // RESTITUISCE true SE LE COORDINATE SONO VALIDE, ALTRIMENTI false
    public boolean isValidPosition(int x, int y) {

    }
    // RESTITUISCE true SE LA CELLA È DISPONIBILE, ALTRIMENTI false (LANCIA ECCEZIONE SE LE COORDINATE NON SONO VALIDE)
    public boolean isCellAvailable(int x, int y) throws InvalidPositionException {

    }

    // ==============================
    // METODI DI GESTIONE PLACEMENT
    // ==============================

    // POSIZIONA UN ELEMENTO NELLA CELLA ALLE COORDINATE (x,y)
    // LANCIA ECCEZIONE SE:
    // - LE COORDINATE SONO INVALIDE
    // - LA CELLA ALLE COORDINATE (x,y) È GIÀ OCCUPATA
    public void placeElement(int x, int y, CityElement element)
            throws InvalidPositionException, CellAlreadyOccupiedException {

    }

    // RIMUOVE L'ELEMENTO DALLA CELLA ALLE COORDINATE (x,y)
    // LANCIA ECCEZIONE SE:
    // - LE COORDINATE SONO INVALIDE
    // - LA CELLA ALLE COORDINATE (x,y) È GIÀ VUOTA
    public CityElement removeElement(int x, int y)
            throws InvalidPositionException, CellIsEmptyException {

    }

    //============================
    //METODI DI UTILITY GLOBALE
    //============================

    //RIPORTA LA GRIGLIA ALLO STATO INIZIALE (DA CHIARIRE SE SERVE)
    public void reset() {

    }
}