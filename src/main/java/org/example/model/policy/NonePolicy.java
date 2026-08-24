package org.example.model.policy;

import org.example.enums.PolicyType;

/**
 * Policy neutrale che non modifica gli effetti del tick
 */
public final class NonePolicy implements Policy {

    @Override
    public PolicyType getType() {
        return PolicyType.NONE;
    }

    @Override
    public int modifyBudgetDelta(int baseBudgetDelta) {
        return baseBudgetDelta;
    }

    @Override
    public int modifyPopulationDelta(int basePopulationDelta) {
        return basePopulationDelta;
    }

    @Override
    public int modifyPollutionDelta(int basePollutionDelta) {
        return basePollutionDelta;
    }

    @Override
    public int modifyHappinessDelta(int baseHappinessDelta) {
        return baseHappinessDelta;
    }
}