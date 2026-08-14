package org.example.city;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CityStateTest {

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
    void pollutionShouldNotGoBelowZero() {

        CityState state = new CityState(
                250,
                40,
                5,
                70,
                0
        );

        state.applyPollutionDelta(-10);

        assertEquals(0, state.getPollution());
    }

    @Test
    void pollutionShouldNotExceedOneHundred() {

        CityState state = new CityState(
                250,
                40,
                95,
                70,
                0
        );

        state.applyPollutionDelta(10);

        assertEquals(100, state.getPollution());
    }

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
    void happinessShouldNotGoBelowZero() {

        CityState state = new CityState(
                250,
                40,
                15,
                5,
                0
        );

        state.applyHappinessDelta(-10);

        assertEquals(0, state.getHappiness());
    }

    @Test
    void happinessShouldNotExceedOneHundred() {

        CityState state = new CityState(
                250,
                40,
                15,
                95,
                0
        );

        state.applyHappinessDelta(10);

        assertEquals(100, state.getHappiness());
    }

    @Test
    void applyTickDeltaShouldUpdateCurrentTick() {

        CityState state = new CityState(
                250,
                40,
                15,
                70,
                0
        );

        state.applyTickDelta(1);

        assertEquals(1, state.getCurrentTick());
    }
}