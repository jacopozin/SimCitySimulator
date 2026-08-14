package org.example.policy;

import org.example.enums.PolicyType;

// Policy che favorisce crescita economica e industriale
public final class IndustrialPolicy implements Policy {

    // Aumenta il budget di 20 unità
    private static final int BUDGET_DELTA = 20;

    // Aumenta la popolazione di 5 unità
    private static final int POPULATION_DELTA = 5;

    // Aumenta l'inquinamento di 8 punti percentuali
    private static final float POLLUTION_DELTA = 8.0f;

    // Riduce la felicità di 5 punti percentuali
    private static final float HAPPINESS_DELTA = -5.0f;

    @Override
    public PolicyType getType() {
        return PolicyType.INDUSTRIAL;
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