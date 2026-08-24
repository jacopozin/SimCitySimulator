package org.example.model.policy;

import org.example.enums.PolicyType;

/**
 * Comportamento comune a tutte le policy
 */
public interface Policy {

    /**
     * @return il tipo della policy
     */
    PolicyType getType();

    /**
     * Modifica l'effetto della policy sul budget
     */
    int modifyBudgetDelta(int baseBudgetDelta);

    /**
     * Modifica l'effetto della policy sulla popolazione
     */
    int modifyPopulationDelta(int basePopulationDelta);

    /**
     * Modifica l'inquinamento in punti percentuali
     */
    int modifyPollutionDelta(int basePollutionDelta);

    /**
     * Modifica la felicità in punti percentuali
     */
    int modifyHappinessDelta(int baseHappinessDelta);

    /**
     * Applica il delta aggiuntivo introdotto dalla policy
     */
    static int applyPolicyDelta(int baseDelta, int policyDelta) {
        return baseDelta + policyDelta;
    }
}