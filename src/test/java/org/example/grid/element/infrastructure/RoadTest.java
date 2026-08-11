package org.example.grid.element.infrastructure;

import org.example.grid.element.ElementType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoadTest {

    // Creazione dell'oggetto da testare
    private final Road road = new Road();

    // Verifica che l'oggetto sia una sottoclasse di Infrastructure
    @Test
    void isAnInfrastructure() {
        assertInstanceOf(Infrastructure.class, road);
    }

    // Verifica che il metodo getType() restituisca l'ElementType giusto
    @Test
    void hasRoadType() {
        assertEquals(ElementType.ROAD, road.getType());
    }

    // Verifica che i "Base Values" siano corretti
    @Test
    void hasExpectedBaseValues() {
        assertEquals(0, road.getBaseCost());
        assertEquals(0, road.getBasePopulation());
        assertEquals(0f, road.getBasePollution());
        assertEquals(0f, road.getBaseHappiness());
    }

    // Verifica che i "Delta Values" siano corretti
    @Test
    void hasExpectedDeltaValues() {
        assertEquals(0, road.getBudgetDelta());
        assertEquals(0, road.getPopulationDelta());
        assertEquals(0f, road.getPollutionDelta());
        assertEquals(0f, road.getHappinessDelta());
    }
}