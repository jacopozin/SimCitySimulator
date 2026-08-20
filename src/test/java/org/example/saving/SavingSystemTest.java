package org.example.saving;

import org.example.city.City;
import org.example.city.CityState;
import org.example.grid.Grid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class SavingSystemTest {

    @TempDir
    Path tempDir;

    private final SavingSystem savingSystem = new SavingSystem();

    private City buildSampleCity() {
        CityState cityState = new CityState(
                250,
                40,
                15,
                70,
                3
        );
        Grid grid = new Grid(8, 6);
        return new City(cityState, grid);
    }

    // Save

    @Test
    void saveShouldCreateFileAtGivenPath() throws IOException {
        City city = buildSampleCity();
        String path = tempDir.resolve("save.json").toString();

        savingSystem.save(city, path);

        File file = new File(path);
        assertTrue(file.exists());
        assertTrue(file.length() > 0);
    }

    @Test
    void saveShouldWriteAllCityStateFieldsToJson() throws IOException {
        City city = buildSampleCity();
        String path = tempDir.resolve("save.json").toString();

        savingSystem.save(city, path);

        String content = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(path)));

        assertTrue(content.contains("\"width\""));
        assertTrue(content.contains("\"height\""));
        assertTrue(content.contains("\"budget\""));
        assertTrue(content.contains("\"population\""));
        assertTrue(content.contains("\"happiness\""));
        assertTrue(content.contains("\"pollution\""));
        assertTrue(content.contains("\"currentTick\""));
    }

    @Test
    void saveShouldThrowIOExceptionWhenPathIsInvalid() {
        City city = buildSampleCity();

        // Directory non esiste e non vi si puo' scrivere, quindi ci si aspetta una IOException (FileNotFoundException)
        String invalidPath = tempDir.resolve("no-such-dir").resolve("save.json").toString();

        assertThrows(IOException.class, () -> savingSystem.save(city, invalidPath));
    }

    // Load

    @Test
    void loadShouldReturnCityWithCorrectGridDimensions() throws IOException {
        City original = buildSampleCity();
        String path = tempDir.resolve("save.json").toString();
        savingSystem.save(original, path);

        City loaded = savingSystem.load(path);

        assertEquals(original.getGrid().getWidth(), loaded.getGrid().getWidth());
        assertEquals(original.getGrid().getHeight(), loaded.getGrid().getHeight());
    }

    @Test
    void loadShouldReturnCityWithCorrectCityStateValues() throws IOException {
        City original = buildSampleCity();
        String path = tempDir.resolve("save.json").toString();
        savingSystem.save(original, path);

        City loaded = savingSystem.load(path);
        CityState loadedState = loaded.getCityState();
        CityState originalState = original.getCityState();

        assertEquals(originalState.getBudget(), loadedState.getBudget());
        assertEquals(originalState.getPopulation(), loadedState.getPopulation());
        assertEquals(originalState.getHappiness(), loadedState.getHappiness());
        assertEquals(originalState.getPollution(), loadedState.getPollution());
        assertEquals(originalState.getCurrentTick(), loadedState.getCurrentTick());
    }

    @Test
    void loadShouldReturnNewCityInstanceDistinctFromOriginal() throws IOException {
        City original = buildSampleCity();
        String path = tempDir.resolve("save.json").toString();
        savingSystem.save(original, path);

        City loaded = savingSystem.load(path);

        assertNotNull(loaded);
        assertNotSame(original, loaded);
        assertNotSame(original.getCityState(), loaded.getCityState());
        assertNotSame(original.getGrid(), loaded.getGrid());
    }

    @Test
    void loadShouldThrowIOExceptionWhenFileDoesNotExist() {
        String missingPath = tempDir.resolve("does-not-exist.json").toString();

        assertThrows(IOException.class, () -> savingSystem.load(missingPath));
    }

    @Test
    void loadShouldThrowExceptionWhenFileContainsInvalidJson() throws IOException {
        Path malformed = tempDir.resolve("malformed.json");
        java.nio.file.Files.write(malformed, "{ this is not valid json".getBytes());

        assertThrows(IOException.class, () -> savingSystem.load(malformed.toString()));
    }

    @Test
    void loadShouldThrowExceptionWhenRequiredFieldIsMissing() throws IOException {
        Path incomplete = tempDir.resolve("incomplete.json");
        // "width" e' omesso
        String json = "{\"height\":5,\"budget\":10,\"population\":0,\"happiness\":0,\"pollution\":0,\"currentTick\":0}";
        java.nio.file.Files.write(incomplete, json.getBytes());

        assertThrows(NullPointerException.class, () -> savingSystem.load(incomplete.toString()));
    }

    // Save + load

    @Test
    void saveThenLoadShouldRoundTripCityStateExactly() throws IOException {
        CityState cityState = new CityState(999, 123, 42, 88, 17);
        Grid grid = new Grid(20, 20);
        City original = new City(cityState, grid);

        String path = tempDir.resolve("roundtrip.json").toString();
        savingSystem.save(original, path);
        City loaded = savingSystem.load(path);

        assertEquals(20, loaded.getGrid().getWidth());
        assertEquals(20, loaded.getGrid().getHeight());
        assertEquals(999, loaded.getCityState().getBudget());
        assertEquals(123, loaded.getCityState().getPopulation());
        assertEquals(42, loaded.getCityState().getPollution());
        assertEquals(88, loaded.getCityState().getHappiness());
        assertEquals(17, loaded.getCityState().getCurrentTick());
    }

    @Test
    void saveThenLoadShouldRoundTripWithZeroValues() throws IOException {
        CityState cityState = new CityState(0, 0, 0, 0, 0);
        Grid grid = new Grid(5, 5);
        City original = new City(cityState, grid);

        String path = tempDir.resolve("zeros.json").toString();
        savingSystem.save(original, path);
        City loaded = savingSystem.load(path);

        assertEquals(0, loaded.getCityState().getBudget());
        assertEquals(0, loaded.getCityState().getPopulation());
        assertEquals(0, loaded.getCityState().getPollution());
        assertEquals(0, loaded.getCityState().getHappiness());
        assertEquals(0, loaded.getCityState().getCurrentTick());
    }

    @Test
    void saveThenLoadShouldRoundTripWithNonSquareGrid() throws IOException {
        CityState cityState = new CityState(50, 10, 5, 60, 2);
        Grid grid = new Grid(3, 12);
        City original = new City(cityState, grid);

        String path = tempDir.resolve("nonsquare.json").toString();
        savingSystem.save(original, path);
        City loaded = savingSystem.load(path);

        assertEquals(3, loaded.getGrid().getWidth());
        assertEquals(12, loaded.getGrid().getHeight());
    }
}
