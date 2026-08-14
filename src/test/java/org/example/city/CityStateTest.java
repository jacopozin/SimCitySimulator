package org.example.city;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CityStateTest {

    private static final float TOLERANCE = 0.0001f;

    @Test
    void constructorShouldInitializeStateCorrectly() {

        CityState state = new CityState(
                250,
                40,
                15.0f,
                70.0f,
                0
        );

        assertEquals(250, state.getBudget());
        assertEquals(40, state.getPopulation());
        assertEquals(15.0f, state.getPollution(), TOLERANCE);
        assertEquals(70.0f, state.getHappiness(), TOLERANCE);
        assertEquals(0, state.getCurrentTick());
    }

    @Test
    void applyBudgetDeltaShouldUpdateBudget() {

        CityState state = new CityState(
                250,
                40,
                15.0f,
                70.0f,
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
                15.0f,
                70.0f,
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
                15.0f,
                70.0f,
                0
        );

        state.applyPollutionDelta(10.0f);

        assertEquals(
                25.0f,
                state.getPollution(),
                TOLERANCE
        );
    }

    @Test
    void pollutionShouldNotGoBelowZero() {

        CityState state = new CityState(
                250,
                40,
                5.0f,
                70.0f,
                0
        );

        state.applyPollutionDelta(-10.0f);

        assertEquals(
                0.0f,
                state.getPollution(),
                TOLERANCE
        );
    }

    @Test
    void pollutionShouldNotExceedOneHundred() {

        CityState state = new CityState(
                250,
                40,
                95.0f,
                70.0f,
                0
        );

        state.applyPollutionDelta(10.0f);

        assertEquals(
                100.0f,
                state.getPollution(),
                TOLERANCE
        );
    }

    @Test
    void applyHappinessDeltaShouldUpdateHappiness() {

        CityState state = new CityState(
                250,
                40,
                15.0f,
                70.0f,
                0
        );

        state.applyHappinessDelta(5.0f);

        assertEquals(
                75.0f,
                state.getHappiness(),
                TOLERANCE
        );
    }

    @Test
    void happinessShouldNotGoBelowZero() {

        CityState state = new CityState(
                250,
                40,
                15.0f,
                5.0f,
                0
        );

        state.applyHappinessDelta(-10.0f);

        assertEquals(
                0.0f,
                state.getHappiness(),
                TOLERANCE
        );
    }

    @Test
    void happinessShouldNotExceedOneHundred() {

        CityState state = new CityState(
                250,
                40,
                15.0f,
                95.0f,
                0
        );

        state.applyHappinessDelta(10.0f);

        assertEquals(
                100.0f,
                state.getHappiness(),
                TOLERANCE
        );
    }

    @Test
    void applyTickDeltaShouldUpdateCurrentTick() {

        CityState state = new CityState(
                250,
                40,
                15.0f,
                70.0f,
                0
        );

        state.applyTickDelta(1);

        assertEquals(1, state.getCurrentTick());
    }
}