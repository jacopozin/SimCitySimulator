package org.example.grid.element.infrastructure;

import org.example.grid.element.ElementType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PowerPlantTest {

    // Creazione dell'oggetto da testare
    private final PowerPlant powerPlant = new PowerPlant();

    // Verifica che l'oggetto sia una sottoclasse di Infrastructure
    @Test
    void isAnInfrastructure() {
        assertInstanceOf(Infrastructure.class, powerPlant);
    }

    // Verifica che il metodo getType() restituisca l'ElementType giusto
    @Test
    void hasPowerPlantType() {
        assertEquals(ElementType.POWER_PLANT, powerPlant.getType());
    }

    // Verifica che i "Base Values" siano corretti
    @Test
    void hasExpectedBaseValues() {
        assertEquals(0, powerPlant.getBaseCost());
        assertEquals(0, powerPlant.getBasePopulation());
        assertEquals(0f, powerPlant.getBasePollution());
        assertEquals(0f, powerPlant.getBaseHappiness());
    }

    // Verifica che i "Delta Values" siano corretti
    @Test
    void hasExpectedDeltaValues() {
        assertEquals(0, powerPlant.getBudgetDelta());
        assertEquals(0, powerPlant.getPopulationDelta());
        assertEquals(0f, powerPlant.getPollutionDelta());
        assertEquals(0f, powerPlant.getHappinessDelta());
    }
}