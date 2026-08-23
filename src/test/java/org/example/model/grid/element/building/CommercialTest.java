package org.example.model.grid.element.building;

import org.example.enums.ElementType;
import org.example.model.grid.element.building.Building;
import org.example.model.grid.element.building.Commercial;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommercialTest {

    // Creazione dell'oggetto da testare
    private final Commercial commercial = new Commercial();

    // Verifica che l'oggetto sia una sottoclasse di Building
    @Test
    void isABuilding() {
        assertInstanceOf(Building.class, commercial);
    }

    // Verifica che il metodo getType() restituisca l'ElementType giusto
    @Test
    void hasCommercialType() {
        assertEquals(ElementType.COMMERCIAL, commercial.getType());
    }

    // Verifica che i "Base Values" siano corretti
    @Test
    void hasExpectedBaseValues() {
        assertEquals(50, commercial.getBaseCost());
        assertEquals(0, commercial.getBasePopulation());
        assertEquals(1, commercial.getBasePollution());
        assertEquals(2, commercial.getBaseHappiness());
    }

    // Verifica che i "Delta Values" siano corretti
    @Test
    void hasExpectedDeltaValues() {
        assertEquals(10, commercial.getBudgetDelta());
        assertEquals(0, commercial.getPopulationDelta());
        assertEquals(1, commercial.getPollutionDelta());
        assertEquals(1, commercial.getHappinessDelta());
    }
}