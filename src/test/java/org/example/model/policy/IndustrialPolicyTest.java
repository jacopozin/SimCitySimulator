package org.example.model.policy;

import org.example.enums.PolicyType;
import org.example.model.policy.IndustrialPolicy;
import org.example.model.policy.Policy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IndustrialPolicyTest {

    @Test
    void getTypeShouldReturnIndustrial() {
        Policy policy = new IndustrialPolicy();

        PolicyType result = policy.getType();

        assertEquals(PolicyType.INDUSTRIAL, result);
    }

    @Test
    void budgetShouldIncreaseByTwenty() {
        Policy policy = new IndustrialPolicy();

        int result = policy.modifyBudgetDelta(100);

        assertEquals(120, result);
    }

    @Test
    void populationShouldIncreaseByFive() {
        Policy policy = new IndustrialPolicy();

        int result = policy.modifyPopulationDelta(20);

        assertEquals(25, result);
    }

    @Test
    void pollutionShouldIncreaseByEightPoints() {
        Policy policy = new IndustrialPolicy();

        int result = policy.modifyPollutionDelta(3);

        assertEquals(11, result);
    }

    // HAPPINESS: effetto -5

    @Test
    void happinessAboveReductionShouldBeReducedNormally() {
        Policy policy = new IndustrialPolicy();

        int result = policy.modifyHappinessDelta(10);

        assertEquals(5, result);
    }

    @Test
    void happinessEqualToReductionShouldBecomeZero() {
        Policy policy = new IndustrialPolicy();

        int result = policy.modifyHappinessDelta(5);

        assertEquals(0, result);
    }

    @Test
    void happinessBelowReductionShouldBecomeNegative() {
        Policy policy = new IndustrialPolicy();

        int result = policy.modifyHappinessDelta(3);

        assertEquals(-2, result);
    }

    @Test
    void zeroHappinessDeltaShouldBecomeNegative() {
        Policy policy = new IndustrialPolicy();

        int result = policy.modifyHappinessDelta(0);

        assertEquals(-5, result);
    }

    @Test
    void negativeHappinessDeltaShouldBeMadeMoreNegative() {
        Policy policy = new IndustrialPolicy();

        int result = policy.modifyHappinessDelta(-2);

        assertEquals(-7, result);
    }
}