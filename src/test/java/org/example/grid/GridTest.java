package org.example.grid;

import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.exceptions.InvalidPositionException;
import org.example.grid.element.ICityElement;
import org.example.grid.element.building.*;
import org.example.grid.element.infrastructure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class GridTest {

    // Griglia 5x6: abbastanza piccola da ragionare a mente sui casi limite
    // (angolo, bordo, centro), ma abbastanza grande da avere una cella
    //  con 8 vicini validi e almeno una cella di bordo non-angolo.
    private static final int WIDTH = 5;
    private static final int HEIGHT = 6;
    //NOTA: se si decide di cambiare le coordinate allora vanno cambiati anche alcuni casi limite dei test

    private Grid grid;

    @BeforeEach
    void setUp() {
        grid = new Grid(WIDTH, HEIGHT);
    }

    // NOTA: i primi 3 metodi che testeremo saranno i metodi
    // "helper" principali su cui si baseranno anche altri tests.
    // E' quindi importante prima di tutto testare la correttezza di tali metodi
    // =================================
    // METODO isValidPosition
    // =================================

    // Verifica che isValidPosition restituisca "true" per le coordinate INTERNE E POSITIVE
    // alla griglia, mentre "false" per le coordinate ESTERNE E NEGATIVE.
    @ParameterizedTest(name = "isValidPosition({0}, {1}) = {2}")
    @CsvSource({
            "4, 3, true",    // coordinata INTERNA
            "0, 0, true",     // ANGOLO, confine valido (limite inferiore)
            "4, 5, true",     // ANGOLO, confine valido (limite superiore, WIDTH-1/HEIGHT-1)
            "-1, 2, false",   // x NEGATIVO
            "2, -1, false",   // y NEGATIVO
            "-1, -2, false",  // ENTRAMBI NEGATIVI
            "5, 2, false",    // x == WIDTH (FUORI per un'unità)
            "2, 6, false",    // y == HEIGHT (FUORI per un'unità)
            "5, 6, false"     // ENTRAMBI FUORI
    })
    void isValidPositionReturnsExpectedResult(int x, int y, boolean expected) {
        assertEquals(expected, grid.isValidPosition(x, y));
    }

    // =================================
    // METODO getCellAt
    // =================================

    // Verifica che il metodo ritorni la cella della griglia di coordinate richieste
    @ParameterizedTest(name = "getCellAt({0}, {1}) returns cell with matching coordinates")
    @CsvSource({
            "4, 3",   // centro
            "0, 0",   // angolo
            "4, 5",   // angolo opposto (WIDTH-1, HEIGHT-1)
            "0, 5",   // angolo
            "4, 0"    // angolo
    })
    void getCellAtValidPositionReturnsCorrectCell(int x, int y) throws InvalidPositionException {
        Cell cell = grid.getCellAt(x, y);
        assertEquals(x, cell.getX());
        assertEquals(y, cell.getY());
    }

    // Verifica che il metodo lanci correttamente l'eccezione "InvalidPositionException"
    // qualora gli si passino come parametri coordinate invalide (test che si basa sulla correttezza
    // del metodo isValidPosition)
    @ParameterizedTest(name = "getCellAt({0}, {1}) throws InvalidPositionException")
    @CsvSource({
            "-1, 2",
            "2, -1",
            "5, 2",
            "2, 6"
    })
    void getCellAtInvalidPositionThrowsException(int x, int y) {
        assertThrows(InvalidPositionException.class, () -> grid.getCellAt(x, y));
    }

    // =================================
    // METODO getAllCells
    // =================================

    // Verifica che la lista creata dal metodo sia della lunghezza giusta per
    // contenere TUTTA la griglia (width * height)
    @Test
    void getAllCellsReturnsCorrectNumberOfCells() {
        assertEquals(WIDTH * HEIGHT, grid.getAllCells().size());
    }

    /*
    // Verifica che tutte le celle vengano inserite nella lista UNA SOLA VOLTA,
    // quindi verifica che non ci siano duplicati
    // COMMENTARE CON GRIGLIE PICCOLE
    @Test
    void getAllCellsContainsEveryCellExactlyOnce() throws InvalidPositionException {
        List<Cell> allCells = grid.getAllCells();

        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                Cell expected = grid.getCellAt(x, y);
                assertEquals(1, Collections.frequency(allCells, expected));
            }
        }
    }
    */

    // Metodo HELPER che passa al test method tutte le coordinate interne alla griglia
    private static Stream<Arguments> allCoordinates() {
        Stream.Builder<Arguments> builder = Stream.builder();
        for (int x = 0; x < WIDTH; x++)
            for (int y = 0; y < HEIGHT; y++)
                builder.add(Arguments.of(x, y));
        return builder.build();
    }

    // Verifica che tutte le celle vengano inserite nella lista UNA SOLA VOLTA,
    // quindi verifica che non ci siano duplicati
    // COMMENTARE CON GRIGLIE MEDIO-GRANDI
    @ParameterizedTest(name = "getAllCells() contains cell ({0}, {1}) exactly once")
    @MethodSource("allCoordinates")
    void getAllCellsContainsEveryCellExactlyOnce(int x, int y) throws InvalidPositionException {
        Cell expected = grid.getCellAt(x, y);
        assertEquals(1, Collections.frequency(grid.getAllCells(), expected));
    }

    // NOTA: PER GRIGLIE PARTICOLARMENTE GRANDI (e.g 20x20) questo metodo produce 400 esiti nel log,
    // il che diventa illeggibile. E' consigliabile quindi, nel caso in cui si volesse testare il metodo
    // getAllCells(), usare il PRIMO metodo. Nel caso in cui si volesse (coscientemente)
    // produrre un log specifico riguardante TUTTE le celle (per verificare magari quale cella esattamente
    // viene duplicata) allora commentare il primo metodo e scommentare questo.
    // IN GENERALE: per griglie grandi è sconsigliato utilizzare di default questo metodo di testing.

    // =================================
    // COSTRUTTORE / STATO INIZIALE
    // =================================

    // Verifica che le dimensioni restituite dai metodi getter siano corrette
    @Test
    void constructorSetsWidthAndHeight() {
        assertEquals(5, grid.getWidth());
        assertEquals(6, grid.getHeight());
    }

    // Verifica che il costruttore crei una griglia con tutte celle VUOTE
    @Test
    void constructorCreatesAllCellsEmpty() {
        for (Cell cell : grid.getAllCells()) {
            assertTrue(cell.isEmpty());
        }
    }

    // Verifica che il costruttore lanci l'eccezione IllegalArgumentException (unchecked) qualora
    // le dimensioni inserite siano negative o nulle
    @ParameterizedTest(name = "constructor with dimensions ({0}, {1}) throws IllegalArgumentException")
    @CsvSource({
            "0, 6",
            "5, 0",
            "-1, 6",
            "5, -1",
            "0, 0",
            "-2, -2"
    })
    void constructorWithNonPositiveDimensionsThrowsException(int width, int height) {
        assertThrows(IllegalArgumentException.class, () -> new Grid(width, height));
    }

    // =================================
    // METODO placeElement
    // =================================

    // Verifica che il metodo inserisca l'oggetto nella cella alle coordinate richieste
    @Test
    void placeElementOnEmptyCellStoresIt() throws InvalidPositionException, CellAlreadyOccupiedException {
        ICityElement element = new Residential();
        grid.placeElement(2, 3, element);

        assertSame(element, grid.getCellAt(2, 3).getElement());
    }

    // Verifica che il metodo lanci "CellAlreadyOccupiedException" qualora si cercasse di piazzare un elemento
    // all'interno di una cella PIENA
    @Test
    void placeElementOnOccupiedCellThrowsException() throws InvalidPositionException, CellAlreadyOccupiedException {
        grid.placeElement(2, 3, new Residential());

        assertThrows(CellAlreadyOccupiedException.class, () -> grid.placeElement(2, 3, new Road()));
    }

    // Verifica che il metodo lanci InvalidPositionException qualora si cercasse di piazzare un elemento
    // in una cella con coordinate invalide (NEGATIVE OPPURE FUORI LIMITE)
    // NOTA: un solo caso di test in quanto ci basiamo sulla correttezza di isValidPosition
    // per tutti gli altri casi di coordinate invalide.
    @Test
    void placeElementOnInvalidPositionThrowsException() {
        assertThrows(InvalidPositionException.class, () -> grid.placeElement(-1, 2, new Residential()));
    }

    // =================================
    // METODO isCellAvailable
    // =================================

    // NOTA: per questi tests basta una sola cella (un solo caso di test) in quanto
    // per come è fatto il metodo, esso assume lo stesso comportamento per ogni cella
    // (il comportamento non cambia in base alle coordinate), ed inoltre ci si basa
    // sulla correttezza di "getCellAt" e "isEmpty" di Cell

    // Verifica che il metodo ritorni "true" qualora si ispezionasse una cella VUOTA
    @Test
    void isCellAvailableReturnsTrueOnEmptyCell() throws InvalidPositionException {
        assertTrue(grid.isCellAvailable(2, 3));
    }

    // Verifica che il metodo ritorni "false" qualora si ispezionasse una cella PIENA
    @Test
    void isCellAvailableReturnsFalseOnOccupiedCell() throws InvalidPositionException, CellAlreadyOccupiedException {
        grid.placeElement(2, 3, new Residential());
        assertFalse(grid.isCellAvailable(2, 3));
    }

    // =================================
    // METODO getAllElements
    // =================================

    // Verifica che il metodo restituisca una "List" VUOTA se chiamato su una griglia vuota
    @Test
    void getAllElementsIsEmptyOnEmptyGrid() {
        assertTrue(grid.getAllElements().isEmpty());
    }

    // Verifica che il metodo restituisca una "List" con dimensioni corrette e coincidenti col numero di
    // elementi presenti nella griglia
    @Test
    void getAllElementsReturnsCorrectNumberOfElements() throws InvalidPositionException, CellAlreadyOccupiedException {
        grid.placeElement(0, 0, new Residential());
        grid.placeElement(3, 4, new Road());
        grid.placeElement(4, 1, new Park());

        assertEquals(3, grid.getAllElements().size());
    }

    // Verifica che il metodo restituisca una "List" contenente TUTTI gli elementi inseriti
    // NOTA: non ci serve verificare che non ci siano duplicati, in quanto il successo del test precendente
    // e di questo sono già conferma di ciò. Se infatti ci fossero duplicati almeno uno non passerebbe.
    @Test
    void getAllElementsContainsPlacedElements() throws InvalidPositionException, CellAlreadyOccupiedException {
        ICityElement residential = new Residential();
        ICityElement road = new Road();
        ICityElement park = new Park();
        grid.placeElement(0, 0, residential);
        grid.placeElement(3, 4, road);
        grid.placeElement(4, 1, park);

        List<ICityElement> elements = grid.getAllElements();

        assertTrue(elements.contains(residential));
        assertTrue(elements.contains(road));
        assertTrue(elements.contains(park));
    }

    // =================================
    // METODO getOccupiedCells
    // =================================

    // Verifica che il metodo restituisca una "List" VUOTA se chiamato su una griglia vuota
    @Test
    void getOccupiedCellsIsEmptyOnEmptyGrid() {
        assertTrue(grid.getOccupiedCells().isEmpty());
    }

    // Verifica che il metodo restituisca una "List" con dimensioni corrette e coincidenti col numero di
    // celle occupate presenti nella griglia
    @Test
    void getOccupiedCellsReturnsCorrectNumberOfCells() throws InvalidPositionException, CellAlreadyOccupiedException {
        grid.placeElement(0, 0, new Residential());
        grid.placeElement(3, 4, new Road());
        grid.placeElement(4, 1, new Park());

        assertEquals(3, grid.getOccupiedCells().size());
    }

    // Verifica che il metodo restituisca una "List" contenente TUTTE le celle occupate
    // NOTA: non ci serve verificare che non ci siano duplicati, in quanto il successo del test precendente
    // e di questo sono già conferma di ciò. Se infatti ci fossero duplicati almeno uno non passerebbe.
    @Test
    void getOccupiedCellsContainsPlacedCells() throws InvalidPositionException, CellAlreadyOccupiedException {
        grid.placeElement(0, 0, new Residential());
        grid.placeElement(3, 4, new Road());
        grid.placeElement(4, 1, new Park());

        List<Cell> occupiedCells = grid.getOccupiedCells();

        assertTrue(occupiedCells.contains(grid.getCellAt(0, 0)));
        assertTrue(occupiedCells.contains(grid.getCellAt(3, 4)));
        assertTrue(occupiedCells.contains(grid.getCellAt(4, 1)));
    }

    // =================================
    // METODO getNearbyCells
    // =================================

    // Verifica che il metodo applicato ad una cella INTERNA ritorni una "List"
    // con 8 elementi e che tali 8 elementi siano le celle vicine
    @Test
    void nearbyCellsOfCenterCellReturnsEightCells() throws InvalidPositionException {
        List<Cell> nearby = grid.getNearbyCells(2, 2);

        assertEquals(8, nearby.size());
        assertTrue(nearby.containsAll(List.of(
                grid.getCellAt(1,1), grid.getCellAt(2,1), grid.getCellAt(3,1),
                grid.getCellAt(1,2),                            grid.getCellAt(3,2),
                grid.getCellAt(1,3), grid.getCellAt(2,3), grid.getCellAt(3,3)
        )));
    }

    // Verifica che il metodo applicato ad una cella in ANGOLO ritorni una "List"
    // con 3 celle e che tali 3 celle siano le celle vicine
    @Test
    void nearbyCellsOfCornerCellReturnsThreeCells() throws InvalidPositionException {
        List<Cell> nearby = grid.getNearbyCells(0, 0);

        assertEquals(3, nearby.size());
        assertTrue(nearby.containsAll(List.of(
                                           grid.getCellAt(1,0),
                grid.getCellAt(0,1), grid.getCellAt(1,1)
        )));
    }

    // Verifica che il metodo applicato ad una cella di BORDO ritorni una "List"
    // con 5 celle e che tali 5 celle siano le celle vicine
    @Test
    void nearbyCellsOfEdgeCellReturnsFiveCells() throws InvalidPositionException {
        List<Cell> nearby = grid.getNearbyCells(0, 2);

        assertEquals(5, nearby.size());
        assertTrue(nearby.containsAll(List.of(
                grid.getCellAt(0,1), grid.getCellAt(1,1),
                                           grid.getCellAt(1,2),
                grid.getCellAt(0,3), grid.getCellAt(1,3)
        )));
    }

    // NOTA: non serve testare tutti gli angoli/bordi in quanto per com'è fatto il metodo
    // esso tratta in modo identico tutti gli angoli/bordi (i due for-loops sono simmetrici rispetto
    // alle coordinate, per cui se non funziona per un bordo/angolo, allora non funziona per nessuno)


    // Verifica che il metodo lanci l'eccezione InvalidPositionException qualora
    // gli si passino delle coordinate invalide (NEGATIVE O FUORI LIMITE)
    @Test
    void nearbyCellsOnInvalidPositionThrowsException() {
        assertThrows(InvalidPositionException.class, () -> grid.getNearbyCells(-1, 2));
    }

    // =================================
    // METODO getNearbyElements
    // =================================

    // Verifica che il metodo restituisca una "List" con solo gli elementi delle celle vicine PIENE
    // NOTA: basta un solo test in quanto ci basiamo sulla correttezza del metodo "getNearbyCells"
    @Test
    void getNearbyElementsFiltersOutEmptyCells() throws InvalidPositionException, CellAlreadyOccupiedException {
        ICityElement residential = new Residential();
        ICityElement road = new Road();
        grid.placeElement(2, 2, residential);  // vicino di (3,2)
        grid.placeElement(4, 3, road);         // vicino di (3,2)
        // il resto dei vicini di (3,2) restano vuoti

        List<ICityElement> nearbyElements = grid.getNearbyElements(3, 2);

        assertEquals(2, nearbyElements.size());
        assertTrue(nearbyElements.containsAll(List.of(residential, road)));
    }

    // =================================
    // METODO reset
    // =================================

    // Verifica che il metodo svuoti tutta la griglia (ci basiamo sulla correttezza di
    // "placeElement" e "getAllCells")
    @Test
    void resetEmptiesAllCells() throws InvalidPositionException, CellAlreadyOccupiedException {
        grid.placeElement(0, 0, new Residential());
        grid.placeElement(3, 4, new Road());

        grid.reset();

        for (Cell cell : grid.getAllCells()) {
            assertTrue(cell.isEmpty());
        }
    }

    // Verifica che il metodo non cambi le dimensioni della griglia dopo averla svuotata
    @Test
    void resetPreservesDimensions() {
        grid.reset();

        assertEquals(WIDTH, grid.getWidth());
        assertEquals(HEIGHT, grid.getHeight());
    }

}

