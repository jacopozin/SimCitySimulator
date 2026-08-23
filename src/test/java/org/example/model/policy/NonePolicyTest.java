package org.example.model.policy;

import org.example.enums.PolicyType;
import org.example.model.policy.NonePolicy;
import org.example.model.policy.Policy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NonePolicyTest {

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
        assertEquals(8, policy.modifyPollutionDelta(8));
        assertEquals(5, policy.modifyHappinessDelta(5));
    }

    @Test
    void zeroValuesShouldRemainUnchanged() {
        Policy policy = new NonePolicy();

        assertEquals(0, policy.modifyBudgetDelta(0));
        assertEquals(0, policy.modifyPopulationDelta(0));
        assertEquals(0, policy.modifyPollutionDelta(0));
        assertEquals(0, policy.modifyHappinessDelta(0));
    }

    @Test
    void negativeValuesShouldRemainUnchanged() {
        Policy policy = new NonePolicy();

        assertEquals(-20, policy.modifyBudgetDelta(-20));
        assertEquals(-10, policy.modifyPopulationDelta(-10));
        assertEquals(-8, policy.modifyPollutionDelta(-8));
        assertEquals(-5, policy.modifyHappinessDelta(-5));
    }
}