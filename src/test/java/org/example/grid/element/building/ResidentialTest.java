package org.example.grid.element.building;

import org.example.grid.element.ElementType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResidentialTest {

    // Creazione dell'oggetto da testare
    private final Residential residential = new Residential();

    // Verifica che l'oggetto sia una sottoclasse di Building
    @Test
    void isABuilding() {
        assertInstanceOf(Building.class, residential);
    }

    // Verifica che il metodo getType() restituisca l'ElementType giusto
    @Test
    void hasResidentialType() {
        assertEquals(ElementType.RESIDENTIAL, residential.getType());
    }

    // Verifica che i "Base Values" siano corretti
    @Test
    void hasExpectedBaseValues() {
        assertEquals(0, residential.getBaseCost());
        assertEquals(0, residential.getBasePopulation());
        assertEquals(0f, residential.getBasePollution());
        assertEquals(0f, residential.getBaseHappiness());
    }

    // Verifica che i "Delta Values" siano corretti
    @Test
    void hasExpectedDeltaValues() {
        assertEquals(0, residential.getBudgetDelta());
        assertEquals(0, residential.getPopulationDelta());
        assertEquals(0f, residential.getPollutionDelta());
        assertEquals(0f, residential.getHappinessDelta());
    }
}
