package org.example.model.grid.element.infrastructure;

import org.example.enums.ElementType;
import org.example.model.grid.element.infrastructure.Infrastructure;
import org.example.model.grid.element.infrastructure.PowerPlant;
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
        assertEquals(80, powerPlant.getBaseCost());
        assertEquals(0, powerPlant.getBasePopulation());
        assertEquals(5, powerPlant.getBasePollution());
        assertEquals(-2, powerPlant.getBaseHappiness());
    }

    // Verifica che i "Delta Values" siano corretti
    @Test
    void hasExpectedDeltaValues() {
        assertEquals(-4, powerPlant.getBudgetDelta());
        assertEquals(0, powerPlant.getPopulationDelta());
        assertEquals(2, powerPlant.getPollutionDelta());
        assertEquals(-1, powerPlant.getHappinessDelta());
    }
}