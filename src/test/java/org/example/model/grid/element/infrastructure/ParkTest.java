package org.example.model.grid.element.infrastructure;

import org.example.enums.ElementType;
import org.example.model.grid.element.infrastructure.Infrastructure;
import org.example.model.grid.element.infrastructure.Park;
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
        assertEquals(30, park.getBaseCost());
        assertEquals(0, park.getBasePopulation());
        assertEquals(-2, park.getBasePollution());
        assertEquals(6, park.getBaseHappiness());
    }

    // Verifica che i "Delta Values" siano corretti
    @Test
    void hasExpectedDeltaValues() {
        assertEquals(-2, park.getBudgetDelta());
        assertEquals(0, park.getPopulationDelta());
        assertEquals(-2, park.getPollutionDelta());
        assertEquals(2, park.getHappinessDelta());
    }
}
