package org.example.policy;

import org.example.enums.PolicyType;

// Policy che favorisce ambiente e qualità della vita
public final class EnvironmentalPolicy implements Policy {

    // Riduce il budget di 10 unità
    private static final int BUDGET_DELTA = -10;

    // Aumenta la popolazione di 2 unità
    private static final int POPULATION_DELTA = 2;

    // Riduce l'inquinamento di 5 punti percentuali
    private static final float POLLUTION_DELTA = -5.0f;

    // Aumenta la felicità di 5 punti percentuali
    private static final float HAPPINESS_DELTA = 5.0f;

    @Override
    public PolicyType getType() {
        return PolicyType.ENVIRONMENTAL;
    }

    @Override
    public int modifyBudgetDelta(int baseBudgetDelta) {
        return Policy.applyPolicyDelta(
                baseBudgetDelta,
                BUDGET_DELTA
        );
    }

    @Override
    public int modifyPopulationDelta(int basePopulationDelta) {
        return Policy.applyPolicyDelta(
                basePopulationDelta,
                POPULATION_DELTA
        );
    }

    @Override
    public float modifyPollutionDelta(float basePollutionDelta) {
        return Policy.applyPolicyDelta(
                basePollutionDelta,
                POLLUTION_DELTA
        );
    }

    @Override
    public float modifyHappinessDelta(float baseHappinessDelta) {
        return Policy.applyPolicyDelta(
                baseHappinessDelta,
                HAPPINESS_DELTA
        );
    }
}