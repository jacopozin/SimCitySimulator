package org.example.model.grid;

import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.model.grid.Cell;
import org.example.model.grid.element.ICityElement;
import org.example.model.grid.element.building.Residential;
import org.example.model.grid.element.infrastructure.Road;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CellTest {

    // ==========================================
    // PRIMA DI OGNI TEST:
    // ==========================================

    private Cell cell;

    //Creazione di un oggetto Cell neutro
    //NOTA: verrà usato in OGNI test
    @BeforeEach
    void setUp() {
        cell = new Cell(0, 0);
    }

    // ==========================================
    // COSTRUTTORE / STATO INIZIALE
    // ==========================================

    // Verifica la correttezza dei metodi "getter"
    @Test
    void constructorStoresGivenCoordinates() {
        //Istanza locale necessaria al metodo di test
        cell = new Cell(3, 7);
        assertEquals(3, cell.getX());
        assertEquals(7, cell.getY());
    }

    // Verifica che le celle appena inizializzate siano vuote
    @Test
    void newCellIsEmpty() {
        assertTrue(cell.isEmpty());
    }

    // Verifica che le celle appena inizializzate non abbiano elementi al loro interno
    @Test
    void newCellHasNoElement() {
        assertNull(cell.getElement());
    }

    // ==========================================
    // setElement SU CELLA VUOTA
    // ==========================================

    // Verifica che il metodo "setElement" immagazzini l'oggetto dentro la cella
    @Test
    void settingValidElementOnEmptyCellStoresIt() {
        ICityElement element = new Residential();

        assertDoesNotThrow(() -> cell.setElement(element));
        assertSame(element, cell.getElement());
    }

    // Verifica che il metodo "setElement" cambi lo stato della cella da VUOTO a NON VUOTO
    @Test
    void settingValidElementOnEmptyCellMakesItNonEmpty() throws CellAlreadyOccupiedException {
        cell.setElement(new Residential());

        assertFalse(cell.isEmpty());
    }

    // Verifica che il metodo "setElement" lanci l'eccezione unchecked NullPointerException
    // qualora si cerchi di passare un oggetto "null"
    @Test
    void settingNullElementThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> cell.setElement(null));
    }

    // Verifica che il metodo "setElement" lasci invariato lo stato "vuoto" qualora si passi un oggetto null
    @Test
    void settingNullElementKeepsCellEmpty() throws CellAlreadyOccupiedException {
        try {
            cell.setElement(null);
        } catch (NullPointerException e) {
            // Ignoriamo l'eccezione NullPointerException (non gestiamo l'eccezione
            // CellAlreadyOccupiedException in quanto il metodo termina prima di poterla lanciare)
        }
        assertTrue(cell.isEmpty());
    }

    // ==========================================
    // setElement SU CELLA GIÀ OCCUPATA
    // ==========================================

    // Verifica che il metodo "setElement" lanci CellAlreadyOccupiedException qualora
    // si cercasse di passare un oggetto ad una cella già occupata
    @Test
    void settingValidElementOnOccupiedCellThrowsException() throws CellAlreadyOccupiedException {
        cell.setElement(new Residential());

        assertThrows(CellAlreadyOccupiedException.class, () -> cell.setElement(new Road()));
    }

    // Verifica che il metodo "setElement" non sovrascriva l'oggetto corrente nella cella qualora
    // essa non sia vuota
    @Test
    void settingValidElementOnOccupiedCellDoesNotOverwriteExistingElement() throws CellAlreadyOccupiedException {
        ICityElement original = new Residential();
        cell.setElement(original);

        try {
            cell.setElement(new Road());
        } catch (CellAlreadyOccupiedException ignored) {
            // il lancio dell'eccezione CellAlreadyOccupiedException è atteso e lo ignoreremo
        }

        assertSame(original, cell.getElement());
    }

    // Verifica che il metodo "setElement" lanci l'eccezione (unchecked) NullPointerException
    // qualora gli venga passato un oggetto null (la cella contiene un oggetto valido)
    @Test
    void settingNullElementOnOccupiedCellThrowsNullPointerException() throws CellAlreadyOccupiedException {
        cell.setElement(new Residential());
        assertThrows(NullPointerException.class, () -> cell.setElement(null));
    }

    // Verifica che il metodo "setElement" non sovrascriva l'oggetto corrente nella cella
    // qualora gli venga passato un oggetto null (la cella ha un oggetto valido al suo interno)
    @Test
    void settingNullElementOnOccupiedCellDoesNotOverwriteExistingElement() throws CellAlreadyOccupiedException {
        ICityElement original = new Residential();
        cell.setElement(original);

        try {
            cell.setElement(null);
        } catch (CellAlreadyOccupiedException | NullPointerException ignored) {
            // il lancio dell'eccezione NullPointerException è atteso e lo ignoreremo
        }

        assertSame(original, cell.getElement());
    }
}