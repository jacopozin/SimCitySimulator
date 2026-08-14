package org.example.policy;

import org.example.enums.PolicyType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EnvironmentalPolicyTest {

    private static final float TOLERANCE = 0.0001f;

    @Test
    void getTypeShouldReturnEnvironmental() {
        Policy policy = new EnvironmentalPolicy();

        PolicyType result = policy.getType();

        assertEquals(PolicyType.ENVIRONMENTAL, result);
    }

    // BUDGET: effetto -10

    @Test
    void budgetAboveReductionShouldBeReducedNormally() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyBudgetDelta(20);

        assertEquals(10, result);
    }

    @Test
    void budgetEqualToReductionShouldBecomeZero() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyBudgetDelta(10);

        assertEquals(0, result);
    }

    @Test
    void budgetBelowReductionShouldNotBecomeNegative() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyBudgetDelta(5);

        assertEquals(0, result);
    }

    @Test
    void zeroBudgetDeltaShouldRemainZero() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyBudgetDelta(0);

        assertEquals(0, result);
    }

    @Test
    void negativeBudgetDeltaShouldNotBeMadeMoreNegative() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyBudgetDelta(-5);

        assertEquals(-5, result);
    }

    // POPULATION: effetto +2

    @Test
    void populationShouldIncreaseByTwo() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyPopulationDelta(10);

        assertEquals(12, result);
    }

    // POLLUTION: effetto -5 punti

    @Test
    void pollutionAboveReductionShouldBeReducedNormally() {
        Policy policy = new EnvironmentalPolicy();

        float result = policy.modifyPollutionDelta(8.0f);

        assertEquals(3.0f, result, TOLERANCE);
    }

    @Test
    void pollutionEqualToReductionShouldBecomeZero() {
        Policy policy = new EnvironmentalPolicy();

        float result = policy.modifyPollutionDelta(5.0f);

        assertEquals(0.0f, result, TOLERANCE);
    }

    @Test
    void pollutionBelowReductionShouldNotBecomeNegative() {
        Policy policy = new EnvironmentalPolicy();

        float result = policy.modifyPollutionDelta(3.0f);

        assertEquals(0.0f, result, TOLERANCE);
    }

    @Test
    void zeroPollutionDeltaShouldRemainZero() {
        Policy policy = new EnvironmentalPolicy();

        float result = policy.modifyPollutionDelta(0.0f);

        assertEquals(0.0f, result, TOLERANCE);
    }

    @Test
    void negativePollutionDeltaShouldNotBeMadeMoreNegative() {
        Policy policy = new EnvironmentalPolicy();

        float result = policy.modifyPollutionDelta(-2.0f);

        assertEquals(-2.0f, result, TOLERANCE);
    }

    // HAPPINESS: effetto +5 punti

    @Test
    void happinessShouldIncreaseByFivePoints() {
        Policy policy = new EnvironmentalPolicy();

        float result = policy.modifyHappinessDelta(2.0f);

        assertEquals(7.0f, result, TOLERANCE);
    }
}