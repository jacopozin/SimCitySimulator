package org.example.grid.element.building;

import org.example.grid.element.ElementType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IndustrialTest {

    // Creazione dell'oggetto da testare
    private final Industrial industrial = new Industrial();

    // Verifica che l'oggetto sia una sottoclasse di Building
    @Test
    void isABuilding() {
        assertInstanceOf(Building.class, industrial);
    }

    // Verifica che il metodo getType() restituisca l'ElementType giusto
    @Test
    void hasIndustrialType() {
        assertEquals(ElementType.INDUSTRIAL, industrial.getType());
    }

    // Verifica che i "Base Values" siano corretti
    @Test
    void hasExpectedBaseValues() {
        assertEquals(0, industrial.getBaseCost());
        assertEquals(0, industrial.getBasePopulation());
        assertEquals(0f, industrial.getBasePollution());
        assertEquals(0f, industrial.getBaseHappiness());
    }

    // Verifica che i "Delta Values" siano corretti
    @Test
    void hasExpectedDeltaValues() {
        assertEquals(0, industrial.getBudgetDelta());
        assertEquals(0, industrial.getPopulationDelta());
        assertEquals(0f, industrial.getPollutionDelta());
        assertEquals(0f, industrial.getHappinessDelta());
    }
}

