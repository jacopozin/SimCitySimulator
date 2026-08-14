package org.example.policy;

import org.example.enums.PolicyType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PolicyFactoryTest {

    private final PolicyFactory factory = new PolicyFactory();

    @Test
    void noneTypeShouldCreateNonePolicy() {
        Policy policy = factory.create(PolicyType.NONE);

        assertInstanceOf(NonePolicy.class, policy);
        assertEquals(PolicyType.NONE, policy.getType());
    }

    @Test
    void environmentalTypeShouldCreateEnvironmentalPolicy() {
        Policy policy = factory.create(PolicyType.ENVIRONMENTAL);

        assertInstanceOf(EnvironmentalPolicy.class, policy);
        assertEquals(PolicyType.ENVIRONMENTAL, policy.getType());
    }

    @Test
    void industrialTypeShouldCreateIndustrialPolicy() {
        Policy policy = factory.create(PolicyType.INDUSTRIAL);

        assertInstanceOf(IndustrialPolicy.class, policy);
        assertEquals(PolicyType.INDUSTRIAL, policy.getType());
    }

    @Test
    void nullTypeShouldThrowNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> factory.create(null)
        );
    }
}