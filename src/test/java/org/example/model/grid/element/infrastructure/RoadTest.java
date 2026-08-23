package org.example.model.grid.element.infrastructure;

import org.example.enums.ElementType;
import org.example.model.grid.element.infrastructure.Infrastructure;
import org.example.model.grid.element.infrastructure.Road;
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
        assertEquals(10, road.getBaseCost());
        assertEquals(0, road.getBasePopulation());
        assertEquals(0, road.getBasePollution());
        assertEquals(0, road.getBaseHappiness());
    }

    // Verifica che i "Delta Values" siano corretti
    @Test
    void hasExpectedDeltaValues() {
        assertEquals(-1, road.getBudgetDelta());
        assertEquals(0, road.getPopulationDelta());
        assertEquals(0, road.getPollutionDelta());
        assertEquals(0, road.getHappinessDelta());
    }
}