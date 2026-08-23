package org.example.model.grid.element.building;

import org.example.enums.ElementType;
import org.example.model.grid.element.building.Building;
import org.example.model.grid.element.building.Residential;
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
        assertEquals(40, residential.getBaseCost());
        assertEquals(10, residential.getBasePopulation());
        assertEquals(1, residential.getBasePollution());
        assertEquals(2, residential.getBaseHappiness());
    }

    // Verifica che i "Delta Values" siano corretti
    @Test
    void hasExpectedDeltaValues() {
        assertEquals(0, residential.getBudgetDelta());
        assertEquals(2, residential.getPopulationDelta());
        assertEquals(0, residential.getPollutionDelta());
        assertEquals(0, residential.getHappinessDelta());
    }
}
