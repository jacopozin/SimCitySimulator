package org.example.city;

import org.example.enums.PolicyType;
import org.example.grid.Grid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class CityTest {

    private CityState cityState;
    private Grid grid;
    private City city;

    @BeforeEach
    void setUp() {

        cityState = new CityState(
                250,
                40,
                15.0f,
                70.0f,
                0
        );

        grid = new Grid(10, 10);

        city = new City(cityState, grid);
    }

    @Test
    void constructorShouldStoreCityState() {

        assertSame(
                cityState,
                city.getCityState()
        );
    }

    @Test
    void constructorShouldStoreGrid() {

        assertSame(
                grid,
                city.getGrid()
        );
    }

    @Test
    void newCityShouldStartWithNonePolicy() {

        assertEquals(
                PolicyType.NONE,
                city.getActivePolicy().getType()
        );
    }

    @Test
    void switchPolicyToEnvironmentalShouldChangeActivePolicy() {

        city.switchPolicyTo(
                PolicyType.ENVIRONMENTAL
        );

        assertEquals(
                PolicyType.ENVIRONMENTAL,
                city.getActivePolicy().getType()
        );
    }

    @Test
    void switchPolicyToIndustrialShouldChangeActivePolicy() {

        city.switchPolicyTo(
                PolicyType.INDUSTRIAL
        );

        assertEquals(
                PolicyType.INDUSTRIAL,
                city.getActivePolicy().getType()
        );
    }

    @Test
    void switchPolicyToNoneShouldRestoreNoActivePolicy() {

        city.switchPolicyTo(
                PolicyType.ENVIRONMENTAL
        );

        city.switchPolicyTo(
                PolicyType.NONE
        );

        assertEquals(
                PolicyType.NONE,
                city.getActivePolicy().getType()
        );
    }
}