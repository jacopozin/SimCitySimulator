package org.example.model.city;

import org.example.model.city.CityState;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CityStateTest {

    // =========================
    // COSTRUTTORE
    // =========================

    @Test
    void constructorShouldInitializeStateCorrectly() {

        CityState state = new CityState(
                250,
                40,
                15,
                70,
                0
        );

        assertEquals(250, state.getBudget());
        assertEquals(40, state.getPopulation());
        assertEquals(15, state.getPollution());
        assertEquals(70, state.getHappiness());
        assertEquals(0, state.getCurrentTick());
    }

    @ParameterizedTest(name = "constructor with negative {0} throws IllegalArgumentException")
    @CsvSource({
            "budget,     -1, 0, 0, 0, 0",
            "population, 0, -1, 0, 0, 0",
            "pollution,  0, 0, -1, 0, 0",
            "happiness,  0, 0, 0, -1, 0",
            "tick,       0, 0, 0, 0, -1"
    })
    void constructorWithNegativeParameterThrowsException(String variable, int budget, int population, int pollution, int happiness, int currentTick) {
        assertThrows(IllegalArgumentException.class,
                () -> new CityState(budget, population, pollution, happiness, currentTick));
    }

    // ==========================
    // METODO applyBudgetDelta
    // ==========================

    @Test
    void applyBudgetDeltaShouldUpdateBudget() {

        CityState state = new CityState(
                250,
                40,
                15,
                70,
                0
        );

        state.applyBudgetDelta(20);

        assertEquals(270, state.getBudget());
    }

    @Test
    void budgetCannotBecomeNegative() {
        CityState state = new CityState(10, 0, 0, 0, 0);
        state.applyBudgetDelta(-50);
        assertEquals(0, state.getBudget());
    }

    // =============================
    // METODO applyPopulationDelta
    // =============================

    @Test
    void applyPopulationDeltaShouldUpdatePopulation() {

        CityState state = new CityState(
                250,
                40,
                15,
                70,
                0
        );

        state.applyPopulationDelta(5);

        assertEquals(45, state.getPopulation());
    }

    @Test
    void populationCannotBecomeNegative() {
        CityState state = new CityState(0, 10, 0, 0, 0);
        state.applyPopulationDelta(-20);
        assertEquals(0, state.getPopulation());
    }

    // ==============================
    // METODO applyPollutionDelta
    // ==============================

    @Test
    void applyPollutionDeltaShouldUpdatePollution() {

        CityState state = new CityState(
                250,
                40,
                15,
                70,
                0
        );

        state.applyPollutionDelta(10);

        assertEquals(25, state.getPollution());
    }

    @Test
    void pollutionCannotBecomeNegative() {
        CityState state = new CityState(0, 0, 10, 0, 0);
        state.applyPollutionDelta(-40);
        assertEquals(0, state.getPollution());
    }

    @Test
    void pollutionCanExceedOneHundred() {

        CityState state = new CityState(
                250,
                40,
                95,
                70,
                0
        );

        state.applyPollutionDelta(10);

        assertEquals(105, state.getPollution());
    }

    // ============================
    // METODO applyHappinessDelta
    // ============================

    @Test
    void applyHappinessDeltaShouldUpdateHappiness() {

        CityState state = new CityState(
                250,
                40,
                15,
                70,
                0
        );

        state.applyHappinessDelta(5);

        assertEquals(75, state.getHappiness());
    }

    @Test
    void happinessCannotBecomeNegative() {
        CityState state = new CityState(0, 0, 0, 10, 0);
        state.applyHappinessDelta(-30);
        assertEquals(0, state.getHappiness());
    }

    @Test
    void happinessCanExceedOneHundred() {

        CityState state = new CityState(
                250,
                40,
                15,
                95,
                0
        );

        state.applyHappinessDelta(10);

        assertEquals(105, state.getHappiness());
    }

    // ==============================
    // METODO incrementTick
    // ==============================

    @Test
    void incrementTickShouldIncrementCurrentTick() {

        CityState state = new CityState(
                250,
                40,
                15,
                70,
                0
        );

        state.incrementTick();

        assertEquals(1, state.getCurrentTick());
    }
}