package org.example.model.saving;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.city.City;
import org.example.model.city.CityState;
import org.example.model.city.ICity;
import org.example.enums.ElementType;
import org.example.enums.PolicyType;
import org.example.exceptions.SaveLoadException;
import org.example.model.grid.Cell;
import org.example.model.grid.Grid;
import org.example.model.grid.element.ElementFactory;
import org.example.model.saving.SaveLoadManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Usato da SimulationEngine
class SaveLoadManagerTest {

    @TempDir
    Path tempDir;

    private SaveLoadManager saveLoadManager;

    @BeforeEach
    void setUp() {
        saveLoadManager = new SaveLoadManager(new ElementFactory(), new ObjectMapper());
    }

    private City buildEmptyCity() {
        CityState cityState = new CityState(250, 40, 15, 70, 3);
        Grid grid = new Grid();
        return new City(cityState, grid);
    }

    // Costruttore

    // Verifica che un ElementFactory null lancia un'eccezione
    @Test
    void constructorShouldThrowWhenElementFactoryIsNull() {
        assertThrows(NullPointerException.class,
                () -> new SaveLoadManager(null, new ObjectMapper()));
    }

    // Verifica che un ObjectMapper null lancia un'eccezione
    @Test
    void constructorShouldThrowWhenMapperIsNull() {
        assertThrows(NullPointerException.class,
                () -> new SaveLoadManager(new ElementFactory(), null));
    }

    // Metodo saveToFile

    // Verifica che salvare una City null lancia un'eccezione
    @Test
    void saveToFileShouldThrowWhenCityIsNull() {
        String path = tempDir.resolve("save.json").toString();
        assertThrows(NullPointerException.class,
                () -> saveLoadManager.saveToFile(null, path));
    }

    // Verifica che salvare ad un path null lancia un'eccezione
    @Test
    void saveToFileShouldThrowWhenPathIsNull() {
        City city = buildEmptyCity();
        assertThrows(NullPointerException.class,
                () -> saveLoadManager.saveToFile(city, null));
    }

    // Verifica che saveToFile() crea un file sul disco
    @Test
    void saveToFileShouldCreateFileAtGivenPath() throws SaveLoadException {
        City city = buildEmptyCity();
        String path = tempDir.resolve("save.json").toString();

        saveLoadManager.saveToFile(city, path);

        assertTrue(Files.exists(Path.of(path)));
    }

    // Verifica che il JSON salvato include city state, policy ed elementi piazzati
    @Test
    void saveToFileShouldWriteCityStatePolicyAndCellsToJson() throws Exception {
        City city = buildEmptyCity();
        city.switchPolicyTo(PolicyType.ENVIRONMENTAL);
        city.getGrid().placeElement(0, 0, new ElementFactory().create(ElementType.PARK));

        String path = tempDir.resolve("save.json").toString();
        saveLoadManager.saveToFile(city, path);

        String content = Files.readString(Path.of(path));

        assertTrue(content.contains("cityState"));
        assertTrue(content.contains("activePolicyType"));
        assertTrue(content.contains("occupiedCells"));
        assertTrue(content.contains("ENVIRONMENTAL"));
        assertTrue(content.contains("PARK"));
    }

    // Verifica che salvare ad un directory non esistente lancia SaveLoadException
    @Test
    void saveToFileShouldThrowSaveLoadExceptionWhenPathIsInvalid() {
        City city = buildEmptyCity();
        String invalidPath = tempDir.resolve("no-such-dir").resolve("save.json").toString();

        assertThrows(SaveLoadException.class, () -> saveLoadManager.saveToFile(city, invalidPath));
    }

    // Metodo loadFromFile

    // Verifica che caricare da un path null lancia un'eccezione
    @Test
    void loadFromFileShouldThrowWhenPathIsNull() {
        assertThrows(NullPointerException.class, () -> saveLoadManager.loadFromFile(null));
    }

    // Verifica che caricare un file di salvataggio mancante lancia SaveLoadException
    @Test
    void loadFromFileShouldThrowSaveLoadExceptionWhenFileDoesNotExist() {
        String missingPath = tempDir.resolve("does-not-exist.json").toString();
        assertThrows(SaveLoadException.class, () -> saveLoadManager.loadFromFile(missingPath));
    }

    // Verifica che un JSON sintatticamente incorretto lancia SaveLoadException
    @Test
    void loadFromFileShouldThrowSaveLoadExceptionWhenJsonIsMalformed() throws IOException {
        Path malformed = tempDir.resolve("malformed.json");
        Files.writeString(malformed, "{ this is not valid json");

        assertThrows(SaveLoadException.class, () -> saveLoadManager.loadFromFile(malformed.toString()));
    }

    // Verifica che un file JSON senza il field "cityState" lancia un'eccezione
    @Test
    void loadFromFileShouldThrowSaveLoadExceptionWhenCityStateFieldIsMissing() throws IOException {
        Path incomplete = tempDir.resolve("incomplete.json");
        String json = """
                {
                  "activePolicyType": "NONE",
                  "occupiedCells": []
                }
                """;
        Files.writeString(incomplete, json);

        assertThrows(SaveLoadException.class, () -> saveLoadManager.loadFromFile(incomplete.toString()));
    }

    // Verifica che "activePolicyType": null lancia un'eccezione
    @Test
    void loadFromFileShouldThrowSaveLoadExceptionWhenActivePolicyTypeIsExplicitlyNull() throws IOException {
        Path invalid = tempDir.resolve("null-policy.json");
        String json = """
                {
                  "cityState": {"budget": 100, "population": 0, "pollution": 0, "happiness": 0, "currentTick": 0},
                  "activePolicyType": null,
                  "occupiedCells": []
                }
                """;
        Files.writeString(invalid, json);

        assertThrows(SaveLoadException.class, () -> saveLoadManager.loadFromFile(invalid.toString()));
    }

    // Verifica che un enum numerico al posto del nome lancia un'eccezione
    @Test
    void loadFromFileShouldThrowSaveLoadExceptionWhenPolicyTypeIsNumericInsteadOfName() throws IOException {
        // Un numero al posto del nome dell'enum deve essere rifiutato
        Path invalid = tempDir.resolve("numeric-policy.json");
        String json = """
                {
                  "cityState": {"budget": 100, "population": 0, "pollution": 0, "happiness": 0, "currentTick": 0},
                  "activePolicyType": 0,
                  "occupiedCells": []
                }
                """;
        Files.writeString(invalid, json);

        assertThrows(SaveLoadException.class, () -> saveLoadManager.loadFromFile(invalid.toString()));
    }

    // Verifica che un budget negativo lancia un'eccezione
    @Test
    void loadFromFileShouldThrowSaveLoadExceptionWhenBudgetIsNegative() throws IOException {
        Path invalid = tempDir.resolve("negative-budget.json");
        String json = """
                {
                  "cityState": {"budget": -10, "population": 0, "pollution": 0, "happiness": 0, "currentTick": 0},
                  "activePolicyType": "NONE",
                  "occupiedCells": []
                }
                """;
        Files.writeString(invalid, json);

        assertThrows(SaveLoadException.class, () -> saveLoadManager.loadFromFile(invalid.toString()));
    }

    // Verifica che la posizione di una cell fuori dalla griglia lancia un'eccezione
    @Test
    void loadFromFileShouldThrowSaveLoadExceptionWhenCellPositionIsOutOfGridBounds() throws IOException {
        Path invalid = tempDir.resolve("out-of-bounds.json");
        String json = """
                {
                  "cityState": {"budget": 100, "population": 0, "pollution": 0, "happiness": 0, "currentTick": 0},
                  "activePolicyType": "NONE",
                  "occupiedCells": [ {"x": 99, "y": 0, "type": "PARK"} ]
                }
                """;
        Files.writeString(invalid, json);

        assertThrows(SaveLoadException.class, () -> saveLoadManager.loadFromFile(invalid.toString()));
    }

    // Verifica che due celle alle stesse coordinate lancia un'eccezione
    @Test
    void loadFromFileShouldThrowSaveLoadExceptionWhenTwoCellsShareTheSamePosition() throws IOException {
        Path invalid = tempDir.resolve("duplicate-cell.json");
        String json = """
                {
                  "cityState": {"budget": 100, "population": 0, "pollution": 0, "happiness": 0, "currentTick": 0},
                  "activePolicyType": "NONE",
                  "occupiedCells": [
                    {"x": 0, "y": 0, "type": "PARK"},
                    {"x": 0, "y": 0, "type": "ROAD"}
                  ]
                }
                """;
        Files.writeString(invalid, json);

        assertThrows(SaveLoadException.class, () -> saveLoadManager.loadFromFile(invalid.toString()));
    }

    // Save + load

    // Ciclo completo di save e load, tutto del city state dovrebbe tornare come sono entrate
    @Test
    void saveThenLoadShouldRoundTripCityStateExactly() throws SaveLoadException {

        CityState cityState = new CityState(999, 123, 42, 88, 17);
        City original = new City(cityState, new Grid());

        String path = tempDir.resolve("roundtrip.json").toString();
        saveLoadManager.saveToFile(original, path);
        ICity loaded = saveLoadManager.loadFromFile(path);

        assertEquals(999, loaded.getCityState().getBudget());
        assertEquals(123, loaded.getCityState().getPopulation());
        assertEquals(42, loaded.getCityState().getPollution());
        assertEquals(88, loaded.getCityState().getHappiness());
        assertEquals(17, loaded.getCityState().getCurrentTick());
    }

    // Verifica che una policy non default sopravvive il ciclo
    @Test
    void saveThenLoadShouldRoundTripActivePolicy() throws SaveLoadException {
        City original = buildEmptyCity();
        original.switchPolicyTo(PolicyType.INDUSTRIAL);

        String path = tempDir.resolve("policy.json").toString();
        saveLoadManager.saveToFile(original, path);
        ICity loaded = saveLoadManager.loadFromFile(path);

        assertEquals(PolicyType.INDUSTRIAL, loaded.getActivePolicy().getType());
    }

    // Verifica che una city che non cambia policy viene caricata con NONE
    @Test
    void saveThenLoadShouldDefaultToNonePolicyWhenNeverSwitched() throws SaveLoadException {
        City original = buildEmptyCity();

        String path = tempDir.resolve("default-policy.json").toString();
        saveLoadManager.saveToFile(original, path);
        ICity loaded = saveLoadManager.loadFromFile(path);

        assertEquals(PolicyType.NONE, loaded.getActivePolicy().getType());
    }

    //Verifica che gli elementi piazzati e le loro posizione nella griglia sopravvivono il ciclo
    @Test
    void saveThenLoadShouldRoundTripPlacedElementsAndTheirPositions() throws Exception {
        City original = buildEmptyCity();
        ElementFactory factory = new ElementFactory();
        original.getGrid().placeElement(0, 0, factory.create(ElementType.RESIDENTIAL));
        original.getGrid().placeElement(1, 1, factory.create(ElementType.INDUSTRIAL));
        original.getGrid().placeElement(19, 19, factory.create(ElementType.PARK));

        String path = tempDir.resolve("elements.json").toString();
        saveLoadManager.saveToFile(original, path);
        ICity loaded = saveLoadManager.loadFromFile(path);

        List<Cell> occupied = loaded.getGrid().getOccupiedCells();
        assertEquals(3, occupied.size());

        assertEquals(ElementType.RESIDENTIAL, loaded.getGrid().getCellAt(0, 0).getElement().getType());
        assertEquals(ElementType.INDUSTRIAL, loaded.getGrid().getCellAt(1, 1).getElement().getType());
        assertEquals(ElementType.PARK, loaded.getGrid().getCellAt(19, 19).getElement().getType());
    }

    // Verifica che il ciclo funzioni anche quando nessun elemento e' piazzato
    @Test
    void saveThenLoadShouldRoundTripEmptyGridWithNoElements() throws SaveLoadException {
        City original = buildEmptyCity();

        String path = tempDir.resolve("empty.json").toString();
        saveLoadManager.saveToFile(original, path);
        ICity loaded = saveLoadManager.loadFromFile(path);

        assertTrue(loaded.getGrid().getOccupiedCells().isEmpty());
    }

    // Verifica che load() costruisce una nuova City/CityState/Grid, non gli oggetti originali
    @Test
    void loadFromFileShouldReturnNewCityInstanceDistinctFromOriginal() throws SaveLoadException {
        City original = buildEmptyCity();
        String path = tempDir.resolve("distinct.json").toString();
        saveLoadManager.saveToFile(original, path);

        ICity loaded = saveLoadManager.loadFromFile(path);

        assertNotNull(loaded);
        assertNotSame(original, loaded);
        assertNotSame(original.getCityState(), loaded.getCityState());
        assertNotSame(original.getGrid(), loaded.getGrid());
    }
}