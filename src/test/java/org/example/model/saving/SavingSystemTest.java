package org.example.model.saving;

import org.example.model.city.City;
import org.example.model.city.CityState;
import org.example.model.grid.Grid;
import org.example.model.saving.SavingSystem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SavingSystemTest {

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
        Grid grid = new Grid();
        return new City(cityState, grid);
    }

    // Save

    // Verifica che save() crea un file sul disco non vuoto
    @Test
    void saveShouldCreateFileAtGivenPath() throws IOException {
        City city = buildSampleCity();
        String path = tempDir.resolve("save.json").toString();

        savingSystem.save(city, path);

        File file = new File(path);
        assertTrue(file.exists());
        assertTrue(file.length() > 0);
    }

    // Verifica che il JSON salvato contiene tutti i field
    @Test
    void saveShouldWriteAllCityStateFieldsToJson() throws IOException {
        City city = buildSampleCity();
        String path = tempDir.resolve("save.json").toString();

        savingSystem.save(city, path);

        String content = new String(Files.readAllBytes(Paths.get(path)));

        assertTrue(content.contains("\"width\""));
        assertTrue(content.contains("\"height\""));
        assertTrue(content.contains("\"budget\""));
        assertTrue(content.contains("\"population\""));
        assertTrue(content.contains("\"happiness\""));
        assertTrue(content.contains("\"pollution\""));
        assertTrue(content.contains("\"currentTick\""));
    }

    // Verifica che save() lancia un'eccezione quando il directory dove salvare non esiste
    @Test
    void saveShouldThrowIOExceptionWhenPathIsInvalid() {
        City city = buildSampleCity();

        // Directory non esiste e non vi si puo' scrivere, quindi ci si aspetta una IOException (FileNotFoundException)
        String invalidPath = tempDir.resolve("no-such-dir").resolve("save.json").toString();

        assertThrows(IOException.class, () -> savingSystem.save(city, invalidPath));
    }

    // Load

    // Verifica che load() ricostruisce Grid correttamente
    @Test
    void loadShouldReturnCityWithStandardGridDimensions() throws IOException {
        City original = buildSampleCity();
        String path = tempDir.resolve("save.json").toString();
        savingSystem.save(original, path);

        City loaded = savingSystem.load(path);

        assertEquals(Grid.SIZE, loaded.getGrid().getWidth());
        assertEquals(Grid.SIZE, loaded.getGrid().getHeight());
    }

    // Verifica che i valori di CityState caricati combaciano con cio' che e' stato salvato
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

    // Verifica che load() costruisce nuovi City/CityState/Grid, non gli originali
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

    // Verifica che load() lancia un'eccezione quando il file di salvataggio non esiste
    @Test
    void loadShouldThrowIOExceptionWhenFileDoesNotExist() {
        String missingPath = tempDir.resolve("does-not-exist.json").toString();

        assertThrows(IOException.class, () -> savingSystem.load(missingPath));
    }

    // Verifica che load() lancia un'eccezione quando il file non e' un file JSON valido
    @Test
    void loadShouldThrowExceptionWhenFileContainsInvalidJson() throws IOException {
        Path malformed = tempDir.resolve("malformed.json");
        Files.write(malformed, "{ this is not valid json".getBytes());

        assertThrows(IOException.class, () -> savingSystem.load(malformed.toString()));
    }

    // Verifica che load() lancia un'eccezione quando un field e' mancante
    @Test
    void loadShouldThrowExceptionWhenRequiredFieldIsMissing() throws IOException {
        Path incomplete = tempDir.resolve("incomplete.json");
        // "budget" e' omesso
        String json = "{\"population\":0,\"happiness\":0,\"pollution\":0,\"currentTick\":0}";
        Files.write(incomplete, json.getBytes());

        assertThrows(NullPointerException.class, () -> savingSystem.load(incomplete.toString()));
    }

    // Save + load

    // Ciclo completo di save e load, tutti i parametri dovrebbero tornare come sono entrati
    @Test
    void saveThenLoadShouldRoundTripCityStateExactly() throws IOException {
        CityState cityState = new CityState(999, 123, 42, 88, 17);
        Grid grid = new Grid();
        City original = new City(cityState, grid);

        String path = tempDir.resolve("roundtrip.json").toString();
        savingSystem.save(original, path);
        City loaded = savingSystem.load(path);

        assertEquals(Grid.SIZE, loaded.getGrid().getWidth());
        assertEquals(Grid.SIZE, loaded.getGrid().getHeight());
        assertEquals(999, loaded.getCityState().getBudget());
        assertEquals(123, loaded.getCityState().getPopulation());
        assertEquals(42, loaded.getCityState().getPollution());
        assertEquals(88, loaded.getCityState().getHappiness());
        assertEquals(17, loaded.getCityState().getCurrentTick());
    }

    // Ciclo completo di save e load, ma tutti i parametri sono zero
    @Test
    void saveThenLoadShouldRoundTripWithZeroValues() throws IOException {
        CityState cityState = new CityState(0, 0, 0, 0, 0);
        Grid grid = new Grid();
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
}