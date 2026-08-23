package org.example.model.grid.element.building;

import org.example.enums.ElementType;
import org.example.model.grid.element.building.Building;
import org.example.model.grid.element.building.Industrial;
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
        assertEquals(60, industrial.getBaseCost());
        assertEquals(0, industrial.getBasePopulation());
        assertEquals(4, industrial.getBasePollution());
        assertEquals(-2, industrial.getBaseHappiness());
    }

    // Verifica che i "Delta Values" siano corretti
    @Test
    void hasExpectedDeltaValues() {
        assertEquals(15, industrial.getBudgetDelta());
        assertEquals(0, industrial.getPopulationDelta());
        assertEquals(3, industrial.getPollutionDelta());
        assertEquals(-1, industrial.getHappinessDelta());
    }
}

