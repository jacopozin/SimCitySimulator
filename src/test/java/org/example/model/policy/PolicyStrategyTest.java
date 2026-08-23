package org.example.model.policy;

import org.example.model.policy.EnvironmentalPolicy;
import org.example.model.policy.IndustrialPolicy;
import org.example.model.policy.NonePolicy;
import org.example.model.policy.Policy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PolicyStrategyTest {

    @Test
    void differentStrategiesShouldModifyTheSameInputDifferently() {
        int baseBudgetDelta = 20;

        Policy nonePolicy = new NonePolicy();
        Policy environmentalPolicy = new EnvironmentalPolicy();
        Policy industrialPolicy = new IndustrialPolicy();

        int noneResult =
                nonePolicy.modifyBudgetDelta(baseBudgetDelta);

        int environmentalResult =
                environmentalPolicy.modifyBudgetDelta(baseBudgetDelta);

        int industrialResult =
                industrialPolicy.modifyBudgetDelta(baseBudgetDelta);

        assertEquals(20, noneResult);
        assertEquals(10, environmentalResult);
        assertEquals(40, industrialResult);
    }
}