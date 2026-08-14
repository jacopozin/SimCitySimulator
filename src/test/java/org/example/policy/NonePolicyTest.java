package org.example.policy;

import org.example.enums.PolicyType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NonePolicyTest {

    private static final float TOLERANCE = 0.0001f;

    @Test
    void getTypeShouldReturnNone() {
        Policy policy = new NonePolicy();

        PolicyType result = policy.getType();

        assertEquals(PolicyType.NONE, result);
    }

    @Test
    void positiveValuesShouldRemainUnchanged() {
        Policy policy = new NonePolicy();

        assertEquals(20, policy.modifyBudgetDelta(20));
        assertEquals(10, policy.modifyPopulationDelta(10));
        assertEquals(
                8.0f,
                policy.modifyPollutionDelta(8.0f),
                TOLERANCE
        );
        assertEquals(
                5.0f,
                policy.modifyHappinessDelta(5.0f),
                TOLERANCE
        );
    }

    @Test
    void zeroValuesShouldRemainUnchanged() {
        Policy policy = new NonePolicy();

        assertEquals(0, policy.modifyBudgetDelta(0));
        assertEquals(0, policy.modifyPopulationDelta(0));
        assertEquals(
                0.0f,
                policy.modifyPollutionDelta(0.0f),
                TOLERANCE
        );
        assertEquals(
                0.0f,
                policy.modifyHappinessDelta(0.0f),
                TOLERANCE
        );
    }

    @Test
    void negativeValuesShouldRemainUnchanged() {
        Policy policy = new NonePolicy();

        assertEquals(-20, policy.modifyBudgetDelta(-20));
        assertEquals(-10, policy.modifyPopulationDelta(-10));
        assertEquals(
                -8.0f,
                policy.modifyPollutionDelta(-8.0f),
                TOLERANCE
        );
        assertEquals(
                -5.0f,
                policy.modifyHappinessDelta(-5.0f),
                TOLERANCE
        );
    }
}