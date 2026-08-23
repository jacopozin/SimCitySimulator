package org.example.model.policy;

import org.example.enums.PolicyType;
import org.example.model.policy.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PolicyFactoryTest {

    @Test
    void noneTypeShouldCreateNonePolicy() {
        Policy policy = PolicyFactory.create(PolicyType.NONE);

        assertInstanceOf(NonePolicy.class, policy);
        assertEquals(PolicyType.NONE, policy.getType());
    }

    @Test
    void environmentalTypeShouldCreateEnvironmentalPolicy() {
        Policy policy = PolicyFactory.create(PolicyType.ENVIRONMENTAL);

        assertInstanceOf(EnvironmentalPolicy.class, policy);
        assertEquals(PolicyType.ENVIRONMENTAL, policy.getType());
    }

    @Test
    void industrialTypeShouldCreateIndustrialPolicy() {
        Policy policy = PolicyFactory.create(PolicyType.INDUSTRIAL);

        assertInstanceOf(IndustrialPolicy.class, policy);
        assertEquals(PolicyType.INDUSTRIAL, policy.getType());
    }

    @Test
    void nullTypeShouldThrowNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> PolicyFactory.create(null)
        );
    }
}