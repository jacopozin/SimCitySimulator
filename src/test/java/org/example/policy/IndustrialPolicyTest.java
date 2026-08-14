package org.example.policy;

import org.example.enums.PolicyType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IndustrialPolicyTest {

    private static final float TOLERANCE = 0.0001f;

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

        float result = policy.modifyPollutionDelta(3.0f);

        assertEquals(11.0f, result, TOLERANCE);
    }

    // HAPPINESS: effetto -5 punti

    @Test
    void happinessAboveReductionShouldBeReducedNormally() {
        Policy policy = new IndustrialPolicy();

        float result = policy.modifyHappinessDelta(10.0f);

        assertEquals(5.0f, result, TOLERANCE);
    }

    @Test
    void happinessEqualToReductionShouldBecomeZero() {
        Policy policy = new IndustrialPolicy();

        float result = policy.modifyHappinessDelta(5.0f);

        assertEquals(0.0f, result, TOLERANCE);
    }

    @Test
    void happinessBelowReductionShouldNotBecomeNegative() {
        Policy policy = new IndustrialPolicy();

        float result = policy.modifyHappinessDelta(3.0f);

        assertEquals(0.0f, result, TOLERANCE);
    }

    @Test
    void zeroHappinessDeltaShouldRemainZero() {
        Policy policy = new IndustrialPolicy();

        float result = policy.modifyHappinessDelta(0.0f);

        assertEquals(0.0f, result, TOLERANCE);
    }

    @Test
    void negativeHappinessDeltaShouldNotBeMadeMoreNegative() {
        Policy policy = new IndustrialPolicy();

        float result = policy.modifyHappinessDelta(-2.0f);

        assertEquals(-2.0f, result, TOLERANCE);
    }
}