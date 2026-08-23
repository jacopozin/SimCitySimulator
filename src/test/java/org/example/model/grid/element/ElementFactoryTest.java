package org.example.model.grid.element;

import org.example.enums.ElementType;
import org.example.model.grid.element.ElementFactory;
import org.example.model.grid.element.ICityElement;
import org.example.model.grid.element.building.Commercial;
import org.example.model.grid.element.building.Industrial;
import org.example.model.grid.element.building.Residential;
import org.example.model.grid.element.infrastructure.Park;
import org.example.model.grid.element.infrastructure.PowerPlant;
import org.example.model.grid.element.infrastructure.Road;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ElementFactoryTest {

    //NOTA: non abbiamo utilizzato l'annotazione @BeforeEach perchè l'inizializzazione
    // è semplice (un solo oggetto senza parametri) e senza logica particolare.
    private final ElementFactory factory = new ElementFactory();

    // Verifica che il factory method non ritorni mai null: coerente con
    // il fatto che ICityElement non deve MAI essere null.
    @ParameterizedTest(name = "create({0}) never returns null")
    @EnumSource(ElementType.class)
    void createNeverReturnsNull(ElementType type) {
        assertNotNull(factory.create(type));
    }

    // Fornisce, per ogni ElementType, la classe concreta che ci si aspetta
    // venga istanziata da create(...).
    // Metodo di supporto (helper) al prossimo test method.
    // Essendo un metodo con valore di ritorno NON void, non può essere utilizzata
    // l'annotazione "@BeforeAll".
    private static Stream<Arguments> typeToExpectedClass() {
        return Stream.of(
                Arguments.of(ElementType.RESIDENTIAL, Residential.class),
                Arguments.of(ElementType.INDUSTRIAL,  Industrial.class),
                Arguments.of(ElementType.COMMERCIAL,  Commercial.class),
                Arguments.of(ElementType.PARK,        Park.class),
                Arguments.of(ElementType.ROAD,        Road.class),
                Arguments.of(ElementType.POWER_PLANT, PowerPlant.class)
        );
    }

    // Verifica che un ElementType crei, attraverso il factory method, un oggetto
    // della classe concreta giusta.
    @ParameterizedTest(name = "create({0}) returns an instance of {1}")
    @MethodSource("typeToExpectedClass")
    void createReturnsCorrectConcreteClass(ElementType type, Class<? extends ICityElement> expectedClass) {
        ICityElement element = factory.create(type);
        assertInstanceOf(expectedClass, element);
    }

    // Verifica che il metodo lanci NullPointerException qualora gli si passi un oggetto "null"
    // (tale comportamento in realtà è garantito dal linguaggio, tuttavia è utile che sia documentato)
    @Test
    void createWithNullTypeThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> factory.create(null));
    }
}