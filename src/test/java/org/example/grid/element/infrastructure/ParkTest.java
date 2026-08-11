package org.example.grid.element.infrastructure;

import org.example.grid.element.ElementType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParkTest {

    // Creazione dell'oggetto da testare
    private final Park park = new Park();

    // Verifica che l'oggetto sia una sottoclasse di Infrastructure
    @Test
    void isAnInfrastructure() {
        assertInstanceOf(Infrastructure.class, park);
    }

    // Verifica che il metodo getType() restituisca l'ElementType giusto
    @Test
    void hasParkType() {
        assertEquals(ElementType.PARK, park.getType());
    }

    // Verifica che i "Base Values" siano corretti
    @Test
    void hasExpectedBaseValues() {
        assertEquals(0, park.getBaseCost());
        assertEquals(0, park.getBasePopulation());
        assertEquals(0f, park.getBasePollution());
        assertEquals(0f, park.getBaseHappiness());
    }

    // Verifica che i "Delta Values" siano corretti
    @Test
    void hasExpectedDeltaValues() {
        assertEquals(0, park.getBudgetDelta());
        assertEquals(0, park.getPopulationDelta());
        assertEquals(0f, park.getPollutionDelta());
        assertEquals(0f, park.getHappinessDelta());
    }
}
