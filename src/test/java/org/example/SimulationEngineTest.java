package org.example;

import org.example.city.City;
import org.example.city.CityState;
import org.example.city.ICity;
import org.example.helpers.Snapshot;
import org.example.helpers.CellData;
import org.example.helpers.TickContribution;
import org.example.enums.ElementType;
import org.example.exceptions.InsufficientBudgetException;
import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.exceptions.InvalidPositionException;
import org.example.exceptions.SaveLoadException;
import org.example.grid.Grid;
import org.example.grid.element.ElementFactory;
import org.example.grid.element.ICityElement;
import org.example.saving.ISaveLoadManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SimulationEngineTest {

    // NOTA: gli oggetti saveLoadManagerMock e observerMock sono oggetti FITTIZI
    // implementati con Mockito. Così facendo possiamo isolare la logica (e quindi il testing)
    // di SimulationEngine dagli observers reali e dal sistema di I/O.
    @Mock
    private ISaveLoadManager saveLoadManagerMock;

    @Mock
    private ICityObserver observerMock;

    // Non facciamo il mocking di city in quanto è un oggetto
    // semplice/senza nessun impatto esterno
    private ICity city;
    private SimulationEngine engine;

    @BeforeEach
    void setUp() {
        CityState cityState = new CityState(1000, 0, 0, 0, 0);
        Grid grid = new Grid(5, 6);
        city = new City(cityState, grid);

        engine = new SimulationEngine(city, saveLoadManagerMock, new ElementFactory());
    }

    // ==========================================
    // COSTRUTTORE
    // ==========================================

    // Questi tre metodi verificano che il costruttore di SimulationEngine lanci l'eccezione
    // NullPointerException qualora gli si passi un parametro "null"

    @Test
    void constructorThrowsWhenCityIsNull() {
        assertThrows(NullPointerException.class,
                () -> new SimulationEngine(null, saveLoadManagerMock, new ElementFactory()));
    }

    @Test
    void constructorThrowsWhenSaveLoadManagerIsNull() {
        assertThrows(NullPointerException.class,
                () -> new SimulationEngine(city, null, new ElementFactory()));
    }

    @Test
    void constructorThrowsWhenElementFactoryIsNull() {
        assertThrows(NullPointerException.class,
                () -> new SimulationEngine(city, saveLoadManagerMock, null));
    }

    // =====================================================
    // notifyObservers / registerObserver / removeObserver
    // =====================================================

    // Verifica che il metodo "registerObserver" lanci l'eccezione (unchecked) NullPointerException
    // qualora gli si passi come parametro un oggetto null
    @Test
    void registeringNullObserverThrowsException() {
        assertThrows(NullPointerException.class, () -> engine.registerObserver(null));
    }

    // TEST DI DOCUMENTAZIONE: UN OGGETTO CHE VIENE REGISTRATO DUE VOLTE RICEVE DUE VOLTE LE NOTIFICHE
    // NOTA: QUESTO E' UN COMPORTAMENTO PREVEDIBILE IN QUANTO STIAMO USANDO L'IMPLEMENTAZIONE CLASSICA
    // DELL'OBSERVER PATTERN (CON "LIST")
    @Test
    void registeringSameObserverTwiceNotifiesItTwice() {
        engine.registerObserver(observerMock);
        engine.registerObserver(observerMock);

        engine.notifyObservers();

        verify(observerMock, times(2)).update(any(Snapshot.class));
    }

    // Verifica che il metodo "notifyObservers" chiami il metodo "update(snapshot)"
    // di TUTTI gli observers registrati ESATTAMENTE UNA VOLTA
    @Test
    void notifyObserversCallsUpdateOnEachRegisteredObserver() {
        ICityObserver secondObserverMock = mock(ICityObserver.class);
        engine.registerObserver(observerMock);
        engine.registerObserver(secondObserverMock);

        engine.notifyObservers();

        verify(observerMock).update(any(Snapshot.class));
        verify(secondObserverMock).update(any(Snapshot.class));
    }

    // Verifica che il metodo "notifyObservers" non lanci alcuna eccezione qualora
    // nessun observer si sia registrato
    @Test
    void notifyObserversDoesNotThrowWhenNoObserversRegistered() {
        assertDoesNotThrow(() -> engine.notifyObservers());
    }

    // Verifica che usando il metodo "removeObserver", l'observer disiscritto non venga
    // più notificato
    @Test
    void removedObserverIsNotNotified() {
        engine.registerObserver(observerMock);
        engine.removeObserver(observerMock);

        engine.notifyObservers();

        verifyNoInteractions(observerMock);
    }


    // ==========================================
    // placeElement
    // ==========================================

    // Verifica che il metodo aggiorni correttamente la Grid in caso di piazzamento di un oggetto in una posizione valida
    @Test
    void placeElementOnValidPositionUpdatesGrid() throws InvalidPositionException, CellAlreadyOccupiedException, InsufficientBudgetException {
        engine.placeElement(0, 0, ElementType.RESIDENTIAL);

        // Con i valori attuali (placeholder), verifichiamo almeno che il piazzamento
        // sia avvenuto correttamente nella Grid sottostante
        assertFalse(city.getGrid().getCellAt(0, 0).isEmpty());
    }

    // Verifica che il metodo notifichi il cambiamento delle metriche agli observers (tramite il metodo update())
    // qualora il placement avvenisse con successo
    @Test
    void placeElementNotifiesObserversUpdate() throws InvalidPositionException, CellAlreadyOccupiedException, InsufficientBudgetException {
        engine.registerObserver(observerMock);

        engine.placeElement(0, 0, ElementType.RESIDENTIAL);

        verify(observerMock, atLeastOnce()).update(any(Snapshot.class));
    }

    // Verifica che il metodo notifichi il placement dell'oggetto agli observers qualora esso avvenisse con successo
    @Test
    void placeElementNotifiesObserverOnElementPlaced() throws InvalidPositionException, CellAlreadyOccupiedException, InsufficientBudgetException {
        engine.registerObserver(observerMock);

        engine.placeElement(2, 3, ElementType.ROAD);

        verify(observerMock).onElementPlaced(new CellData(2, 3, ElementType.ROAD));
    }

    // Verifica che il metodo non notifichi NULLA agli observers qualora il placement non sia avvenuto correttamente/
    // qualora sia stata lanciata un'eccezione
    @Test
    void placeElementOnOccupiedCellThrowsExceptionAndDoesNotNotify() throws InvalidPositionException, CellAlreadyOccupiedException, InsufficientBudgetException {
        engine.registerObserver(observerMock);
        engine.placeElement(0, 0, ElementType.ROAD);

        // Reset delle interazioni registrate dal primo placeElement riuscito,
        // per isolare la verifica solo sul secondo tentativo (fallito)
        clearInvocations(observerMock);

        assertThrows(CellAlreadyOccupiedException.class,
                () -> engine.placeElement(0, 0, ElementType.RESIDENTIAL));

        verifyNoInteractions(observerMock);
    }

    // Verifica che il metodo lanci l'eccezione (checked) InvalidPositionException qualora
    // gli si passino delle coordinate non valide
    // NOTA: QUESTO TEST E' UTILE IN QUANTO VERIFICA CHE SIMULATION ENGINE (IN PARTICOLARE placeElement)
    // PROPAGHI CORRETTAMENTE LE ECCEZIONI
    @Test
    void placeElementOnInvalidPositionThrowsException() {
        assertThrows(InvalidPositionException.class,
                () -> engine.placeElement(-1, 0, ElementType.RESIDENTIAL));
    }

    // Verifica che il metodo lanci un'eccezione (unchecked) NullPointerException qualora gli si passi un
    // ElementType di tipo null
    @Test
    void placeElementWithNullTypeThrowsException() {
        assertThrows(NullPointerException.class,
                () -> engine.placeElement(0, 0, null));
    }

    // Verifica che il metodo lanci l'eccezione (checked) InsufficientBudgetException qualora
    // il budget sia minore del costo del CityElement da piazzare e che, in quel caso, non cambi
    // lo stato della Grid associata alla City
    @Test
    void placeElementWithInsufficientBudgetThrowsException() throws InvalidPositionException, CellAlreadyOccupiedException {
        ICityElement expensiveElement = mock(ICityElement.class);
        when(expensiveElement.getBaseCost()).thenReturn(2000); // > budget di 1000

        ElementFactory factoryMock = mock(ElementFactory.class);
        when(factoryMock.create(any())).thenReturn(expensiveElement);

        SimulationEngine engineWithMockFactory =
                new SimulationEngine(city, saveLoadManagerMock, factoryMock);

        assertThrows(InsufficientBudgetException.class,
                () -> engineWithMockFactory.placeElement(0, 0, ElementType.RESIDENTIAL));

        // Verifica che, in caso di budget insufficiente, la cella NON venga occupata
        assertTrue(city.getGrid().getCellAt(0, 0).isEmpty());
    }
}