package org.example.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PolicyTypeTest {

    @Test
    void noneShouldReturnCorrectName() {
        assertEquals(
                "No Active Policy",
                PolicyType.NONE.getName()
        );
    }

    @Test
    void environmentalShouldReturnCorrectName() {
        assertEquals(
                "Environmental Policy",
                PolicyType.ENVIRONMENTAL.getName()
        );
    }

    @Test
    void industrialShouldReturnCorrectName() {
        assertEquals(
                "Industrial Policy",
                PolicyType.INDUSTRIAL.getName()
        );
    }
}