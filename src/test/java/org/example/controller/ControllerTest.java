package org.example.controller;

import org.example.view.ICityObserver;
import org.example.model.simulationEngine.ISimulationEngine;
import org.example.enums.ElementType;
import org.example.enums.PolicyType;
import org.example.exceptions.*;
import org.example.helpers.CellData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ControllerTest {
    // Creazione di un SimulationEngine fittizio
    @Mock
    private ISimulationEngine engine;

    // Creazione di un observer fittizio
    @Mock
    private ICityObserver observer;

    private Controller controller;

    @BeforeEach
    void setUp() {
        controller = new Controller(engine);
    }

    // =======================
    // COSTRUTTORE
    // =======================

    // Verifica che il costruttore lanci NullPointerException qualora gli si passi un
    // controller di tipo null
    @Test
    void constructorThrowsWhenEngineIsNull() {
        assertThrows(NullPointerException.class, () -> new Controller(null));
    }

    // ================================
    // METODO initialize
    // ================================

    // Verifica che il metodo riferisca al SimulationEngine di notificare gli observers
    @Test
    void initializeNotifyTheObservers() {
        controller.initialize();
        verify(engine).notifyObservers();
    }

    // ================================
    // METODO advanceTick
    // ================================

    // Verifica che il metodo chiami correttamente il metodo advanceTick() del SimulationEngine
    @Test
    void advanceTickDelegatesCorrectly() {
        controller.advanceTick();
        verify(engine).advanceTick();
    }

    // =================================
    // METODO switchPolicyTo
    // =================================

    // Verifica che il metodo deleghi correttamente al SimulationEngine il cambiamento di policy
    @ParameterizedTest(name = "{0} policy delegated correctly")
    @EnumSource(PolicyType.class)
    void switchPolicyToDelegatesCorrectly(PolicyType type) {
        controller.switchPolicyTo(type);
        verify(engine).switchPolicyTo(type);
    }

    // Verifica che il metodo deleghi correttamente al SimulationEngine anche nel caso in cui
    // venga passato un oggetto "null"
    @Test
    void switchPolicyToDelegatesEvenWithNull() {
        controller.switchPolicyTo(null);
        verify(engine).switchPolicyTo(null);
    }

    // Verifica che il metodo lanci NullPointerException qualora gli si passi un valore null
    @Test
    void switchPolicyToWithNullTypeThrows() {
        doThrow(new NullPointerException()).when(engine).switchPolicyTo(null);
        assertThrows(NullPointerException.class, () -> controller.switchPolicyTo(null));
    }

    // =================================
    // METODO placeElement
    // =================================

    // Verifica che il metodo (qualora non lanci eccezioni) deleghi correttamente a SimulationEngine
    @Test
    void placeElementDelegatesCorrectly() throws GameActionException, CellAlreadyOccupiedException,
            InvalidPositionException, InsufficientBudgetException {
        controller.placeElement(1, 1, ElementType.RESIDENTIAL);
        verify(engine).placeElement(1, 1, ElementType.RESIDENTIAL);
    }

    // Verifica che il metodo wrappi correttamente l'eccezione CellAlreadyOccupiedException lanciata
    // in una GameActionException (e che abbia una CellAlreadyOccupiedException come "cause")
    @Test
    void placeElementWrapsCellAlreadyOccupiedExceptionCorrectly() throws CellAlreadyOccupiedException,
            InvalidPositionException, InsufficientBudgetException {
        doThrow(new CellAlreadyOccupiedException()).when(engine).placeElement(anyInt(), anyInt(), any(ElementType.class));
        GameActionException e = assertThrows(GameActionException.class, () -> controller.placeElement(10, 10, ElementType.ROAD));
        assertInstanceOf(CellAlreadyOccupiedException.class, e.getCause());
    }

    // Verifica che il metodo wrappi correttamente l'eccezione InvalidPositionException lanciata
    // in una GameActionException (e che abbia una InvalidPositionException come "cause")
    @Test
    void placeElementWrapsInvalidPositionExceptionCorrectly() throws CellAlreadyOccupiedException,
            InvalidPositionException, InsufficientBudgetException {
        doThrow(new InvalidPositionException()).when(engine).placeElement(anyInt(), anyInt(), any(ElementType.class));
        GameActionException e = assertThrows(GameActionException.class, () -> controller.placeElement(10, 10, ElementType.ROAD));
        assertInstanceOf(InvalidPositionException.class, e.getCause());
    }

    // Verifica che il metodo wrappi correttamente l'eccezione InsufficientBudgetException lanciata
    // in una GameActionException (e che abbia una InsufficientBudgetException come "cause")
    @Test
    void placeElementWrapsInsufficientBudgetExceptionCorrectly() throws CellAlreadyOccupiedException,
            InvalidPositionException, InsufficientBudgetException {
        doThrow(new InsufficientBudgetException()).when(engine).placeElement(anyInt(), anyInt(), any(ElementType.class));
        GameActionException e = assertThrows(GameActionException.class, () -> controller.placeElement(10, 10, ElementType.ROAD));
        assertInstanceOf(InsufficientBudgetException.class, e.getCause());
    }

    // ===========================
    // METODO saveGame
    // ===========================

    // Verifica che il metodo (qualora non lanci eccezioni) deleghi correttamente al SimulationEngine
    @Test
    void saveGameDelegatesCorrectly() throws GameActionException, SaveLoadException {
        controller.saveGame("some/path.json");
        verify(engine).save("some/path.json");
    }

    // Verifica che il metodo wrappi correttamente l'eccezione SaveLoadException lanciata
    // in una GameActionException (e che abbia una SaveLoadException come "cause")
    @Test
    void saveGameWrapsSaveLoadExceptionCorrectly() throws SaveLoadException {
        doThrow(new SaveLoadException("some message", new Throwable())).when(engine).save(anyString());
        GameActionException e = assertThrows(GameActionException.class, () -> controller.saveGame("some/path.json"));
        assertInstanceOf(SaveLoadException.class, e.getCause());
    }

    // ====================
    // METODO loadGame
    // ====================

    // Verifica che il metodo deleghi correttamente al SimulationEngine
    @Test
    void loadGameDelegatesCorrectly() throws GameActionException, SaveLoadException {
        controller.loadGame("some/path.json");
        verify(engine).load("some/path.json");
    }

    // Verifica che il metodo wrappi correttamente l'eccezione SaveLoadException lanciata
    // in una GameActionException (e che abbia una SaveLoadException come "cause")
    @Test
    void loadGameWrapsSaveLoadExceptionCorrectly() throws SaveLoadException {
        doThrow(new SaveLoadException("some message", new Throwable())).when(engine).load(anyString());
        GameActionException e = assertThrows(GameActionException.class, () -> controller.loadGame("some/path.json"));
        assertInstanceOf(SaveLoadException.class, e.getCause());
    }

    // Verifica che il metodo restituisca (nel caso in cui non lanci eccezioni) la List<CellData> corretta
    @Test
    void loadGameReturnsTheCorrectList() throws GameActionException {
        //Creiamo una lista di CellData
        List<CellData> expected = new ArrayList<>();
        expected.add(new CellData(1, 2, ElementType.POWER_PLANT));
        expected.add(new CellData(3, 5, ElementType.ROAD));

        when(engine.getOccupiedCellsData()).thenReturn(expected);
        List<CellData> returned = controller.loadGame("some/path.json");
        assertSame(expected, returned);
    }

    // Verifica che il metodo non crei la lista di CellData qualora venga lanciata un'eccezione
    @Test
    void loadGameDoNotCreateListWhenThrows() throws SaveLoadException {
        doThrow(new SaveLoadException("some message", new Throwable())).when(engine).load(anyString());
        assertThrows(GameActionException.class, () -> controller.loadGame("some/path.json"));
        verify(engine, never()).getOccupiedCellsData();
    }

    // ==============================
    // METODO registerObserver
    // ==============================

    // Verifica che il metodo deleghi correttamente al SimulationEngine la registrazione degli observers
    @Test
    void registerObserverDelegatesCorrectly() {
        controller.registerObserver(observer);
        verify(engine).registerObserver(observer);
    }

    // ===============================
    // METODO removeObserver
    // ===============================

    // Verifica che il metodo deleghi correttamente al SimulationEngine la rimozione degli observers
    @Test
    void removeObserverDelegatesCorrectly() {
        controller.removeObserver(observer);
        verify(engine).removeObserver(observer);
    }
}
