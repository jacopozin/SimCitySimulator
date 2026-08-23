package org.example.model.policy;

import org.example.enums.PolicyType;
import org.example.model.policy.EnvironmentalPolicy;
import org.example.model.policy.Policy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EnvironmentalPolicyTest {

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
    void budgetBelowReductionShouldBecomeNegative() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyBudgetDelta(5);

        assertEquals(-5, result);
    }

    @Test
    void zeroBudgetDeltaShouldBecomeNegative() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyBudgetDelta(0);

        assertEquals(-10, result);
    }

    @Test
    void negativeBudgetDeltaShouldBeMadeMoreNegative() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyBudgetDelta(-5);

        assertEquals(-15, result);
    }

    // POPULATION: effetto +2

    @Test
    void populationShouldIncreaseByTwo() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyPopulationDelta(10);

        assertEquals(12, result);
    }

    // POLLUTION: effetto -5

    @Test
    void pollutionAboveReductionShouldBeReducedNormally() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyPollutionDelta(8);

        assertEquals(3, result);
    }

    @Test
    void pollutionEqualToReductionShouldBecomeZero() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyPollutionDelta(5);

        assertEquals(0, result);
    }

    @Test
    void pollutionBelowReductionShouldBecomeNegative() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyPollutionDelta(3);

        assertEquals(-2, result);
    }

    @Test
    void zeroPollutionDeltaShouldBecomeNegative() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyPollutionDelta(0);

        assertEquals(-5, result);
    }

    @Test
    void negativePollutionDeltaShouldBeMadeMoreNegative() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyPollutionDelta(-2);

        assertEquals(-7, result);
    }

    // HAPPINESS: effetto +5

    @Test
    void happinessShouldIncreaseByFivePoints() {
        Policy policy = new EnvironmentalPolicy();

        int result = policy.modifyHappinessDelta(2);

        assertEquals(7, result);
    }
}