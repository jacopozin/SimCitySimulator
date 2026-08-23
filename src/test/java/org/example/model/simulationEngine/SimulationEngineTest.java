package org.example.model.simulationEngine;

import org.example.model.city.City;
import org.example.model.city.CityState;
import org.example.model.city.ICity;
import org.example.model.grid.element.building.Residential;
import org.example.model.grid.element.infrastructure.PowerPlant;
import org.example.model.grid.element.infrastructure.Road;
import org.example.model.policy.Policy;
import org.example.enums.PolicyType;
import org.example.helpers.Snapshot;
import org.example.helpers.CellData;
import org.example.enums.ElementType;
import org.example.exceptions.InsufficientBudgetException;
import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.exceptions.InvalidPositionException;
import org.example.exceptions.SaveLoadException;
import org.example.model.grid.Grid;
import org.example.model.grid.element.ElementFactory;
import org.example.model.grid.element.ICityElement;
import org.example.model.saving.ISaveLoadManager;
import org.example.view.ICityObserver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.ArgumentCaptor;

import java.util.List;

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
        Grid grid = new Grid();
        city = new City(cityState, grid);

        engine = new SimulationEngine(city, saveLoadManagerMock, new ElementFactory());
    }

    // ====================
    // COSTRUTTORE
    // ====================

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

    // ========================
    // METODO getSnapshot
    // ========================

    // Verifica che il metodo restituisca l'oggetto Snapshot con valori corretti
    @Test
    void getSnapshotReturnsCurrentCityStateValues() {
        CityState localCityState = new CityState(100, 200, 300, 400, 5);
        Grid localGrid = new Grid();
        ICity localCity = new City(localCityState, localGrid);
        localCity.switchPolicyTo(PolicyType.INDUSTRIAL);

        SimulationEngine localEngine = new SimulationEngine(localCity, saveLoadManagerMock, new ElementFactory());

        Snapshot snapshot = localEngine.getSnapshot();

        assertEquals(100, snapshot.budget());
        assertEquals(200, snapshot.population());
        assertEquals(300, snapshot.pollution());
        assertEquals(400, snapshot.happiness());
        assertEquals(5, snapshot.currentTick());
        assertEquals(PolicyType.INDUSTRIAL, snapshot.activePolicyType());
    }

    // =============================
    // METODO getOccupiedCellsData
    // =============================

    @Test
    void getOccupiedCellsDataReturnsCorrectCellData() throws InvalidPositionException, CellAlreadyOccupiedException {
        city.getGrid().placeElement(2, 3, new Road());

        List<CellData> data = engine.getOccupiedCellsData();

        assertEquals(1, data.size());
        assertTrue(data.contains(new CellData(2, 3, ElementType.ROAD)));
    }

    // ============================================================
    // METODI notifyObservers / registerObserver / removeObserver
    // ============================================================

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
    void registeringSameObserverTwiceNotifiesItOnce() {
        engine.registerObserver(observerMock);
        engine.registerObserver(observerMock);

        engine.notifyObservers();

        verify(observerMock, times(1)).update(any(Snapshot.class));
    }

    @Test
    void registeringSameObserverTwiceNotifiesElementPlacementOnce()
            throws InvalidPositionException,
            CellAlreadyOccupiedException,
            InsufficientBudgetException {

        engine.registerObserver(observerMock);
        engine.registerObserver(observerMock);

        engine.placeElement(
                2,
                3,
                ElementType.ROAD
        );

        verify(
                observerMock,
                times(1)
        ).onElementPlaced(
                new CellData(
                        2,
                        3,
                        ElementType.ROAD
                )
        );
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


    // ============================
    // METODO placeElement
    // ============================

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
    void placeElementWithInsufficientBudgetThrowsException()
            throws InvalidPositionException,
            CellAlreadyOccupiedException {

        ICityElement expensiveElement =
                mock(ICityElement.class);

        when(expensiveElement.getBaseCost())
                .thenReturn(2000);

        ElementFactory factoryMock =
                mock(ElementFactory.class);

        when(factoryMock.create(any()))
                .thenReturn(expensiveElement);

        SimulationEngine engineWithMockFactory =
                new SimulationEngine(
                        city,
                        saveLoadManagerMock,
                        factoryMock
                );

        engineWithMockFactory.registerObserver(observerMock);

        Snapshot before =
                engineWithMockFactory.getSnapshot();

        assertThrows(
                InsufficientBudgetException.class,
                () -> engineWithMockFactory.placeElement(
                        0,
                        0,
                        ElementType.RESIDENTIAL
                )
        );

        assertTrue(
                city.getGrid()
                        .getCellAt(0, 0)
                        .isEmpty()
        );

        assertEquals(
                before,
                engineWithMockFactory.getSnapshot()
        );

        verifyNoInteractions(observerMock);
    }

    @Test
    void placeElementAppliesBaseEffectsToCityState()
            throws InvalidPositionException,
            CellAlreadyOccupiedException,
            InsufficientBudgetException {

        engine.placeElement(
                0,
                0,
                ElementType.RESIDENTIAL
        );

        CityState state = city.getCityState();

        assertEquals(960, state.getBudget());
        assertEquals(10, state.getPopulation());
        assertEquals(1, state.getPollution());
        assertEquals(2, state.getHappiness());
    }

    @Test
    void placeElementWithBudgetExactlyEqualToCostSucceeds()
            throws InvalidPositionException,
            CellAlreadyOccupiedException,
            InsufficientBudgetException {

        ICity localCity = new City(
                new CityState(
                        40,
                        0,
                        0,
                        0,
                        0
                ),
                new Grid()
        );

        SimulationEngine localEngine =
                new SimulationEngine(
                        localCity,
                        saveLoadManagerMock,
                        new ElementFactory()
                );

        localEngine.placeElement(
                0,
                0,
                ElementType.RESIDENTIAL
        );

        assertEquals(
                0,
                localCity.getCityState().getBudget()
        );

        assertFalse(
                localCity.getGrid()
                        .getCellAt(0, 0)
                        .isEmpty()
        );
    }

    // =====================
    // METODO advanceTick
    // =====================

    // Verifica che il metodo incrementi il currentTick di un'unità
    @Test
    void advanceTickIncrementsCurrentTick() {
        int tickBefore = city.getCityState().getCurrentTick();

        engine.advanceTick();

        assertEquals(tickBefore + 1, city.getCityState().getCurrentTick());
    }

    // Verifica che il metodo notifichi il cambio delle metriche agli observers registrati
    @Test
    void advanceTickNotifiesObservers() {
        engine.registerObserver(observerMock);

        engine.advanceTick();

        verify(observerMock).update(any(Snapshot.class));
    }

    // Verifica che il metodo modifichi correttamente tutte le metriche della città
    // qualora ci sia uno o più oggetti posizionati sulla griglia
    @Test
    void advanceTickAppliesElementContributionsToCityState() throws InvalidPositionException, CellAlreadyOccupiedException {

        // Strada fittizia
        ICityElement mockElement = mock(ICityElement.class);
        when(mockElement.getType()).thenReturn(ElementType.ROAD);
        when(mockElement.getBudgetDelta()).thenReturn(10);
        when(mockElement.getPopulationDelta()).thenReturn(20);
        when(mockElement.getPollutionDelta()).thenReturn(30);
        when(mockElement.getHappinessDelta()).thenReturn(40);

        city.getGrid().placeElement(0, 0, mockElement);
        CityState stateBefore = city.getCityState();
        int budgetBefore = stateBefore.getBudget();
        int populationBefore = stateBefore.getPopulation();
        int pollutionBefore = stateBefore.getPollution();
        int happinessBefore = stateBefore.getHappiness();

        //NOTA: è attiva di default la NONE policy
        engine.advanceTick();

        assertEquals(budgetBefore + 10, stateBefore.getBudget());
        assertEquals(populationBefore + 20, stateBefore.getPopulation());
        assertEquals(pollutionBefore + 30, stateBefore.getPollution());
        assertEquals(happinessBefore + 40, stateBefore.getHappiness());
    }

    // Verifica che il metodo sommi correttamente i contributi di tutti gli elementi presenti sulla griglia
    @Test
    void advanceTickSumsContributionsFromMultipleElements() throws InvalidPositionException, CellAlreadyOccupiedException {
        ICityElement firstElement = mock(ICityElement.class);
        when(firstElement.getType()).thenReturn(ElementType.ROAD);
        when(firstElement.getBudgetDelta()).thenReturn(5);
        when(firstElement.getPopulationDelta()).thenReturn(1);
        when(firstElement.getPollutionDelta()).thenReturn(2);
        when(firstElement.getHappinessDelta()).thenReturn(3);

        ICityElement secondElement = mock(ICityElement.class);
        when(secondElement.getType()).thenReturn(ElementType.ROAD);
        when(secondElement.getBudgetDelta()).thenReturn(7);
        when(secondElement.getPopulationDelta()).thenReturn(8);
        when(secondElement.getPollutionDelta()).thenReturn(9);
        when(secondElement.getHappinessDelta()).thenReturn(10);

        city.getGrid().placeElement(0, 0, firstElement);
        city.getGrid().placeElement(1, 0, secondElement);

        int budgetBefore = city.getCityState().getBudget();
        int populationBefore = city.getCityState().getPopulation();
        int pollutionBefore = city.getCityState().getPollution();
        int happinessBefore = city.getCityState().getHappiness();

        engine.advanceTick();

        // dimostra che i contributi si sommano davvero
        assertEquals(budgetBefore + 12, city.getCityState().getBudget());
        assertEquals(populationBefore + 9, city.getCityState().getPopulation());
        assertEquals(pollutionBefore + 11, city.getCityState().getPollution());
        assertEquals(happinessBefore + 13, city.getCityState().getHappiness());
    }

    // Verifica che il metodo non modifichi le metriche della città applicando i "populationDelta" di
    // edifici residenziali SENZA POWERPLANT NELLE VICINANZE
    @Test
    void advanceTickBlocksPopulationGrowthForResidentialWithoutNearbyPowerPlant() throws InvalidPositionException, CellAlreadyOccupiedException {

        // Edificio residenziale fittizio con populationDelta = 5 e senza power plant vicine
        ICityElement mockResidential = mock(ICityElement.class);
        when(mockResidential.getType()).thenReturn(ElementType.RESIDENTIAL);
        when(mockResidential.getBudgetDelta()).thenReturn(0);
        when(mockResidential.getPopulationDelta()).thenReturn(5);
        when(mockResidential.getPollutionDelta()).thenReturn(0);
        when(mockResidential.getHappinessDelta()).thenReturn(0);

        city.getGrid().placeElement(0, 0, mockResidential);
        int populationBefore = city.getCityState().getPopulation();

        engine.advanceTick();

        // Nessuna PowerPlant vicina: il delta di popolazione viene annullato
        assertEquals(populationBefore, city.getCityState().getPopulation());
    }

    @Test
    void advanceTickDoesNotAllowResidentialGrowthWithDistantPowerPlant()
            throws InvalidPositionException,
            CellAlreadyOccupiedException {

        city.getGrid().placeElement(
                0,
                0,
                new Residential()
        );

        city.getGrid().placeElement(
                4,
                5,
                new PowerPlant()
        );

        int populationBefore =
                city.getCityState().getPopulation();

        engine.advanceTick();

        assertEquals(
                populationBefore,
                city.getCityState().getPopulation()
        );
    }

    // Verifica che un ipotetico edificio (ad esempio residenziale) con populationDelta NEGATIVO
    // applichi il suo delta anche se non è presente una Power Plant nelle vicinanze
    @Test
    void advanceTickAllowsPopulationDeclineForResidentialWithoutNearbyPowerPlant() throws InvalidPositionException, CellAlreadyOccupiedException {
        CityState localCityState = new CityState(1000, 50, 0, 0, 0);
        Grid localGrid = new Grid();

        ICityElement mockResidential = mock(ICityElement.class);
        when(mockResidential.getType()).thenReturn(ElementType.RESIDENTIAL);
        when(mockResidential.getPopulationDelta()).thenReturn(-10);

        localGrid.placeElement(0, 0, mockResidential);
        ICity localCity = new City(localCityState, localGrid);
        SimulationEngine localEngine = new SimulationEngine(localCity, saveLoadManagerMock, new ElementFactory());

        localEngine.advanceTick();

        // population parte da 50 (non 0), quindi il risultato (40) è distinguibile
        // sia da "nessun cambiamento" (50) sia da "azzerato perchè negativo"
        assertEquals(50 - 10, localCityState.getPopulation());
    }

    // Verifica che il metodo modifichi le metriche della città applicando i "populationDelta" degli
    // edifici residenziali CON POWERPLANT(S) NELLE VICINANZE
    @Test
    void advanceTickAllowsPopulationGrowthForResidentialWithNearbyPowerPlant() throws InvalidPositionException, CellAlreadyOccupiedException {

        // Edificio residenziale fittizio con populationDelta = 5
        ICityElement mockResidential = mock(ICityElement.class);
        when(mockResidential.getType()).thenReturn(ElementType.RESIDENTIAL);
        when(mockResidential.getBudgetDelta()).thenReturn(0);
        when(mockResidential.getPopulationDelta()).thenReturn(5);
        when(mockResidential.getPollutionDelta()).thenReturn(0);
        when(mockResidential.getHappinessDelta()).thenReturn(0);

        // PowerPlant fittizia con tutti i delta nulli
        ICityElement mockPowerPlant = mock(ICityElement.class);
        when(mockPowerPlant.getType()).thenReturn(ElementType.POWER_PLANT);
        when(mockPowerPlant.getBudgetDelta()).thenReturn(0);
        when(mockPowerPlant.getPopulationDelta()).thenReturn(0);
        when(mockPowerPlant.getPollutionDelta()).thenReturn(0);
        when(mockPowerPlant.getHappinessDelta()).thenReturn(0);

        city.getGrid().placeElement(0, 0, mockResidential);
        city.getGrid().placeElement(1, 0, mockPowerPlant); // adiacente
        int populationBefore = city.getCityState().getPopulation();

        engine.advanceTick();

        assertEquals(populationBefore + 5, city.getCityState().getPopulation());
    }

    // Verifica che il metodo applichi correttamente i modificatori delle policy
    @Test
    void advanceTickAppliesActivePolicyToAccumulatedDeltas() throws InvalidPositionException, CellAlreadyOccupiedException {
        CityState localCityState = new CityState(500, 50, 20, 60, 0);
        Grid localGrid = new Grid();

        // L'elemento contribuisce con valori piccoli e distinti per ogni metrica
        ICityElement mockElement = mock(ICityElement.class);
        when(mockElement.getType()).thenReturn(ElementType.ROAD);
        when(mockElement.getBudgetDelta()).thenReturn(5);
        when(mockElement.getPopulationDelta()).thenReturn(1);
        when(mockElement.getPollutionDelta()).thenReturn(2);
        when(mockElement.getHappinessDelta()).thenReturn(3);
        localGrid.placeElement(0, 0, mockElement);

        // La Policy riceve il contributo dell'elemento e lo modifica con un +10 fisso
        // su ogni metrica: verifichiamo sia l'input ricevuto sia l'output applicato
        Policy policyMock = mock(Policy.class);
        when(policyMock.modifyBudgetDelta(5)).thenReturn(15);
        when(policyMock.modifyPopulationDelta(1)).thenReturn(11);
        when(policyMock.modifyPollutionDelta(2)).thenReturn(12);
        when(policyMock.modifyHappinessDelta(3)).thenReturn(13);

        ICity cityMock = mock(ICity.class);
        when(cityMock.getGrid()).thenReturn(localGrid);
        when(cityMock.getCityState()).thenReturn(localCityState);
        when(cityMock.getActivePolicy()).thenReturn(policyMock);

        SimulationEngine engineWithMockedCity =
                new SimulationEngine(cityMock, saveLoadManagerMock, new ElementFactory());

        engineWithMockedCity.advanceTick();

        // Stato finale = stato iniziale + effetto della Policy (già comprensivo del contributo dell'elemento)
        assertEquals(500 + 15, localCityState.getBudget());
        assertEquals(50 + 11, localCityState.getPopulation());
        assertEquals(20 + 12, localCityState.getPollution());
        assertEquals(60 + 13, localCityState.getHappiness());
    }

    // Verifica che i modificatori delle policy vengano applicati anche in assenza
    // di celle posizionate sulla griglia
    @Test
    void advanceTickAppliesPolicyEvenWithNoOccupiedCells() {
        CityState localCityState = new CityState(500, 50, 20, 60, 0);
        Grid localGrid = new Grid();

        // Griglia vuota: la Policy deve comunque ricevere 0 come input
        // (nessun contributo accumulato dagli elementi) e il suo effetto
        // fisso deve comunque essere applicato
        Policy policyMock = mock(Policy.class);
        when(policyMock.modifyBudgetDelta(0)).thenReturn(20);
        when(policyMock.modifyPopulationDelta(0)).thenReturn(5);
        when(policyMock.modifyPollutionDelta(0)).thenReturn(8);
        when(policyMock.modifyHappinessDelta(0)).thenReturn(-5);

        ICity cityMock = mock(ICity.class);
        when(cityMock.getGrid()).thenReturn(localGrid);
        when(cityMock.getCityState()).thenReturn(localCityState);
        when(cityMock.getActivePolicy()).thenReturn(policyMock);

        SimulationEngine engineWithMockedCity =
                new SimulationEngine(cityMock, saveLoadManagerMock, new ElementFactory());

        engineWithMockedCity.advanceTick();

        assertEquals(500 + 20, localCityState.getBudget());
        assertEquals(50 + 5, localCityState.getPopulation());
        assertEquals(20 + 8, localCityState.getPollution());
        assertEquals(60 - 5, localCityState.getHappiness());
    }

    // ==========================================
    // METODO switchPolicyTo
    // ==========================================

    // Verifica che il metodo cambi la policy attiva
    @Test
    void switchPolicyToChangesActivePolicy() {
        // Verifico la policy attiva
        assertEquals(PolicyType.NONE, city.getActivePolicy().getType());

        // Attivo la policy "Industriale"
        engine.switchPolicyTo(PolicyType.INDUSTRIAL);
        assertEquals(PolicyType.INDUSTRIAL, city.getActivePolicy().getType());
    }

    // Verifica che il metodo notifichi agli observer e verifica
    // che la notifica sia aggiornata (che lo snapshot contenga la policy nuova)
    @Test
    void switchPolicyToNotifiesObserversWithUpdatedPolicy() {
        engine.registerObserver(observerMock);

        engine.switchPolicyTo(PolicyType.ENVIRONMENTAL);

        ArgumentCaptor<Snapshot> captor = ArgumentCaptor.forClass(Snapshot.class);
        verify(observerMock).update(captor.capture());
        assertEquals(PolicyType.ENVIRONMENTAL, captor.getValue().activePolicyType());
    }

    // Verifica che il metodo propaghi correttamente l'eccezione (unchecked) NullPointerException
    // qualora si passi come parametro un oggetto null
    @Test
    void switchPolicyToWithNullTypeThrowsException() {
        assertThrows(NullPointerException.class, () -> engine.switchPolicyTo(null));
    }

    // Verifica che il metodo non notifichi nulla agli observers in caso venga passato
    // come parametro un oggetto null
    @Test
    void switchPolicyToWithNullTypeDoesNotNotifyObservers() {
        engine.registerObserver(observerMock);
        try {
            engine.switchPolicyTo(null);
        } catch (NullPointerException e) {
            // la ignoriamo
        }

        verifyNoInteractions(observerMock);
    }

    // Verifica che il metodo non modifichi la policy attuale qualora gli si passi
    // un oggetto null
    @Test
    void switchPolicyToWithNullTypeDoesNotChangePolicy() {
        engine.switchPolicyTo(PolicyType.ENVIRONMENTAL);
        try {
            engine.switchPolicyTo(null);
        } catch (NullPointerException e) {
            // la ignoriamo
        }
        assertEquals(PolicyType.ENVIRONMENTAL, engine.getSnapshot().activePolicyType());
    }

    // ==================
    // METODO save
    // ==================

    // Verifica che il metodo chiami correttamente il metodo "saveToFile" dell'oggetto
    // SaveLoadManager
    @Test
    void saveDelegatesToSaveLoadManager() throws SaveLoadException {
        engine.save("some/path.json");

        verify(saveLoadManagerMock).saveToFile(city, "some/path.json");
    }

    // Verifica che il metodo propaghi correttamente l'eccezione (checked) SaveLoadException
    // lanciata dall'oggetto saveLoadManager
    @Test
    void savePropagatesSaveLoadException() throws SaveLoadException {
        doThrow(new SaveLoadException("disk error", new RuntimeException()))
                .when(saveLoadManagerMock).saveToFile(any(), anyString());

        assertThrows(SaveLoadException.class, () -> engine.save("some/path.json"));
    }

    // ====================
    // METODO load
    // ====================

    // Verifica che il metodo (qualora sia stato completato con successo) rimpiazzi i parametri della città attuale
    // con quelli della città caricata dal file
    @Test
    void loadReplacesCurrentCityWithAllValues() throws SaveLoadException {
        CityState loadedState = new CityState(999, 111, 222, 333, 7);
        Grid loadedGrid = new Grid();
        ICity loadedCity = new City(loadedState, loadedGrid);

        when(saveLoadManagerMock.loadFromFile("some/path.json")).thenReturn(loadedCity);

        engine.load("some/path.json");
        Snapshot snapshot = engine.getSnapshot();

        assertEquals(999, snapshot.budget());
        assertEquals(111, snapshot.population());
        assertEquals(222, snapshot.pollution());
        assertEquals(333, snapshot.happiness());
        assertEquals(7, snapshot.currentTick());
    }

    // Verifica che il metodo (qualora non lanci eccezioni) rimpiazzi anche la griglia (oltre che i parametri)
    @Test
    void loadReplacesCurrentGrid() throws SaveLoadException, InvalidPositionException, CellAlreadyOccupiedException {
        // Prima del load, piazziamo un elemento nella griglia "vecchia"
        city.getGrid().placeElement(0, 0, new Road());

        CityState loadedState = new CityState(500, 0, 0, 0, 0);
        Grid loadedGrid = new Grid();
        loadedGrid.placeElement(3, 4, new Residential());
        ICity loadedCity = new City(loadedState, loadedGrid);

        when(saveLoadManagerMock.loadFromFile("some/path.json")).thenReturn(loadedCity);

        engine.load("some/path.json");

        List<CellData> occupiedCells = engine.getOccupiedCellsData();

        // La griglia "nuova" ha (3,4) occupata, NON (0,0) della vecchia griglia
        assertEquals(1, occupiedCells.size());
        assertTrue(occupiedCells.contains(new CellData(3, 4, ElementType.RESIDENTIAL)));
    }

    // Verifica che il metodo (qualora termini con successo) sostituisca anche la policy corrente
    @Test
    void loadReplacesActivePolicy() throws SaveLoadException {
        CityState loadedState = new CityState(500, 0, 0, 0, 0);
        Grid loadedGrid = new Grid();
        ICity loadedCity = new City(loadedState, loadedGrid);
        loadedCity.switchPolicyTo(PolicyType.ENVIRONMENTAL);

        when(saveLoadManagerMock.loadFromFile("some/path.json")).thenReturn(loadedCity);

        engine.load("some/path.json");

        assertEquals(PolicyType.ENVIRONMENTAL, engine.getSnapshot().activePolicyType());
    }

    // Verifica che il metodo load (qualora non lanci eccezioni) notifichi la modifica dei parametri agli observers
    @Test
    void loadNotifiesObserversWithNewState() throws SaveLoadException {
        CityState loadedState = new CityState(999, 111, 222, 333, 7);
        Grid loadedGrid = new Grid();
        ICity loadedCity = new City(loadedState, loadedGrid);

        when(saveLoadManagerMock.loadFromFile(anyString())).thenReturn(loadedCity);
        engine.registerObserver(observerMock);

        engine.load("some/path.json");

        ArgumentCaptor<Snapshot> captor = ArgumentCaptor.forClass(Snapshot.class);
        verify(observerMock).update(captor.capture());
        assertEquals(999, captor.getValue().budget());
        assertEquals(111, captor.getValue().population());
        assertEquals(222, captor.getValue().pollution());
        assertEquals(333, captor.getValue().happiness());
        assertEquals(7, captor.getValue().currentTick());
    }

    // Verifica che il metodo propaghi correttamente l'eccezione (checked) SaveLoadException
    @Test
    void loadPropagatesSaveLoadException() throws SaveLoadException {
        when(saveLoadManagerMock.loadFromFile(anyString()))
                .thenThrow(new SaveLoadException("corrupted file", new RuntimeException()));

        assertThrows(SaveLoadException.class, () -> engine.load("some/path.json"));
    }

    // Verifica che il metodo non cambi le metriche della città
    @Test
    void loadDoesNotReplaceCityValuesWhenExceptionIsThrown() throws SaveLoadException {
        CityState newCityState = new CityState(1, 2, 3, 4, 5);
        Grid newGrid = new Grid();
        engine = new SimulationEngine(new City(newCityState, newGrid), saveLoadManagerMock, new ElementFactory());

        when(saveLoadManagerMock.loadFromFile(anyString()))
                .thenThrow(new SaveLoadException("corrupted file", new RuntimeException()));

        try {
            engine.load("some/path.json");
        } catch (SaveLoadException e) {
            // la ignoriamo
        }

        Snapshot newSnapshot = engine.getSnapshot();
        assertEquals(1, newSnapshot.budget());
        assertEquals(2, newSnapshot.population());
        assertEquals(3, newSnapshot.pollution());
        assertEquals(4, newSnapshot.happiness());
        assertEquals(5, newSnapshot.currentTick());
    }

    // Verifica che il metodo non cambi la policy attiva attuale qualora lanci un'eccezione
    @Test
    void loadDoesNotChangeActivePolicyWhenExceptionIsThrown() throws SaveLoadException {
        // Verifichiamo innanzitutto la policy attiva
        assertEquals(PolicyType.NONE, city.getActivePolicy().getType());

        // Cambiamo la policy
        engine.switchPolicyTo(PolicyType.ENVIRONMENTAL);

        when(saveLoadManagerMock.loadFromFile(anyString()))
                .thenThrow(new SaveLoadException("corrupted file", new RuntimeException()));

        try {
            engine.load("some/path.json");
        } catch (SaveLoadException e) {
            // la ignoriamo
        }
        assertEquals(PolicyType.ENVIRONMENTAL, city.getActivePolicy().getType());
    }

    // Verifica che il metodo non cambi la grid qualora lanci un'eccezione
    @Test
    void loadDoesNotChangeGridWhenExceptionIsThrown() throws InvalidPositionException, CellAlreadyOccupiedException, SaveLoadException {
        city.getGrid().placeElement(0, 0, new Road());
        Grid gridBefore = city.getGrid();

        when(saveLoadManagerMock.loadFromFile(anyString()))
                .thenThrow(new SaveLoadException("corrupted file", new RuntimeException()));

        try {
            engine.load("some/path.json");
        } catch (SaveLoadException e) {
            // la ignoriamo
        }

        // Verifichiamo innanzitutto che sia la stessa istanza
        assertSame(gridBefore, city.getGrid());

        // Verifichiamo che il contenuto sia identico
        assertFalse(city.getGrid().getCellAt(0, 0).isEmpty());
    }


    /*
    // Verifica che il metodo non modifichi l'oggetto City in alcun modo lanciando NullPointerException
    @Test
    void loadDoesNotReplaceCityWhenExceptionIsThrown() throws SaveLoadException, InvalidPositionException, CellAlreadyOccupiedException {
        city.getGrid().placeElement(0, 0, new Road());
        int budgetBefore = city.getCityState().getBudget();
        int populationBefore = city.getCityState().getPopulation();
        int pollutionBefore = city.getCityState().getPollution();
        int happinessBefore = city.getCityState().getHappiness();
        int tickBefore = city.getCityState().getCurrentTick();

        CityState cityStateBefore = city.getCityState();
        Grid gridBefore = city.getGrid();

        engine.switchPolicyTo(PolicyType.ENVIRONMENTAL);

        when(saveLoadManagerMock.loadFromFile(anyString()))
                .thenThrow(new SaveLoadException("corrupted file", new RuntimeException()));

        assertThrows(SaveLoadException.class, () -> engine.load("some/path.json"));

        // Lo stato precedente al load fallito deve restare intatto
        // Controlliamo innanzitutto le metriche della città
        // NOTA: sia per CityState che per Grid controlleremo prima che sia la stessa istanza
        // con "assertSame", e poi controlleremo il contenuto con "assertEquals" e "assertFalse"

        Snapshot newSnapshot = engine.getSnapshot();

        assertEquals(budgetBefore, newSnapshot.budget());
        assertEquals(populationBefore, newSnapshot.population());
        assertEquals(pollutionBefore, newSnapshot.pollution());
        assertEquals(happinessBefore, newSnapshot.happiness());
        assertEquals(tickBefore, newSnapshot.currentTick());

        assertSame(cityStateBefore, city.getCityState());

        // Successivamente controlliamo la grid
        assertSame(gridBefore, city.getGrid());
        assertFalse(city.getGrid().getCellAt(0, 0).isEmpty());

        // Infine controlliamo la policy attiva
        assertEquals(PolicyType.ENVIRONMENTAL, engine.getSnapshot().activePolicyType());
    }
    */

    // Verifica che gli observers non vengano notificati (con nessun tipo di notifica)
    // qualora il load lanci un'eccezione
    @Test
    void loadDoesNotNotifyObserversWhenExceptionIsThrown() throws SaveLoadException {
        when(saveLoadManagerMock.loadFromFile(anyString()))
                .thenThrow(new SaveLoadException("corrupted file", new Exception()));
        engine.registerObserver(observerMock);

        assertThrows(SaveLoadException.class, () -> engine.load("some/path.json"));

        verifyNoInteractions(observerMock);
    }

    // Verifica che il metodo notifichi agli observers prima il successo del load, poi le nuove metriche
    @Test
    void loadCallsOnGameLoadedBeforeNotifyObservers() throws SaveLoadException {
        engine.registerObserver(observerMock);
        when(saveLoadManagerMock.loadFromFile(anyString())).thenReturn(city);

        engine.load("some/path.json");

        InOrder inOrder = inOrder(observerMock);
        inOrder.verify(observerMock).onGameLoaded();
        inOrder.verify(observerMock).update(any(Snapshot.class));
    }

    // Verifica che la notifica "onGameLoaded" venga applicata una volta anche agli observers registrati più volte
    @Test
    void registeringObserverTwiceNotifiesOnGameLoadedOnce() throws SaveLoadException {
        engine.registerObserver(observerMock);
        engine.registerObserver(observerMock);

        when(saveLoadManagerMock.loadFromFile(anyString())).thenReturn(city);

        engine.load("some/path.json");
        verify(observerMock, times(1)).onGameLoaded();
    }

    // Verifica che il metodo notifichi a TUTTI gli observers registrati che il load
    // è avvenuto con successo (onGameLoaded())
    @Test
    void loadNotifiesOnGameLoadedToAllRegisteredObservers() throws SaveLoadException {
        ICityObserver observerMock2 = mock(ICityObserver.class);
        ICityObserver observerMock3 = mock(ICityObserver.class);

        engine.registerObserver(observerMock);
        engine.registerObserver(observerMock2);
        engine.registerObserver(observerMock3);

        when(saveLoadManagerMock.loadFromFile(anyString())).thenReturn(city);
        engine.load("some/path.json");

        verify(observerMock).onGameLoaded();
        verify(observerMock2).onGameLoaded();
        verify(observerMock3).onGameLoaded();
    }

}