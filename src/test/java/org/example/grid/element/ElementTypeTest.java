package org.example.grid.element;

import org.example.enums.ElementType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ElementTypeTest {

    // Verifica che l'enum contenga esattamente i 6 tipi di ElementType previsti,
    // né di più né di meno (utile anche perchè
    // se qualcuno aggiunge/rimuove un tipo, questo test lo segnala subito,
    // ricordando di aggiornare ElementFactory di conseguenza).
    @Test
    void enumContainsExactlySixTypes() {
        assertEquals(6, ElementType.values().length);
    }

    // Test "parametrizzato": lo stesso corpo viene eseguito una volta
    // per OGNI costante dell'enum, generata automaticamente da @EnumSource.
    // Utile per verificare un invariante generale (qui: nessun displayName
    // nullo o vuoto) senza scrivere un metodo per ogni costante.
    @ParameterizedTest(name = "{0} has a non-empty display name")
    @EnumSource(ElementType.class)
    void everyElementTypeHasNonEmptyDisplayName(ElementType type) {
        assertNotNull(type.getName());
        assertFalse(type.getName().isBlank());
    }
    //la verifica del NULL deve avvenire PRIMA perchè se no il test potrebbe
    //lanciare una NullPointerException

    // Test "parametrizzato": verifica che ad ogni tipo dell'enum ElementType
    //sia associato il displayName (String) corretto.
    //NOTA: questo metodo deve essere aggiornato nel caso in cui venisse aggiunto
    //un nuovo ElementType all'enum
    @ParameterizedTest(name = "{0} -> \"{1}\"") //assicura la leggibilità/distinguibilità dei vari test
    @CsvSource({
            "RESIDENTIAL, Residential House",
            "INDUSTRIAL,  Industrial Factory",
            "COMMERCIAL,  Commercial Shop",
            "PARK,        Park",
            "ROAD,        Road",
            "POWER_PLANT, Power Plant"
    })
    void elementTypeHasExpectedDisplayName(ElementType type, String expectedName) {
        assertEquals(expectedName, type.getName());
    }
}
