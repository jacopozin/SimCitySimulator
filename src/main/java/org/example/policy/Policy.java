package org.example.policy;

import org.example.enums.PolicyType;

// Comportamento comune a tutte le policy
public interface Policy {

    // Restituisce il tipo della policy
    PolicyType getType();

    // Modifica l'effetto della policy sul budget
    int modifyBudgetDelta(int baseBudgetDelta);

    // Modifica l'effetto della policy sulla popolazione
    int modifyPopulationDelta(int basePopulationDelta);

    // Modifica l'inquinamento in punti percentuali
    float modifyPollutionDelta(float basePollutionDelta);

    // Modifica la felicità in punti percentuali
    float modifyHappinessDelta(float baseHappinessDelta);

    // Evita che un effetto negativo della policy peggiori un valore già negativo
    static int applyPolicyDelta(int baseDelta, int policyDelta) {

        if (policyDelta < 0) {
            if (baseDelta <= 0) {
                return baseDelta;
            }

            return Math.max(0, baseDelta + policyDelta);
        }

        return baseDelta + policyDelta;
    }

    // Versione per pollution e happiness
    static float applyPolicyDelta(float baseDelta, float policyDelta) {

        if (policyDelta < 0.0f) {
            if (baseDelta <= 0.0f) {
                return baseDelta;
            }

            return Math.max(0.0f, baseDelta + policyDelta);
        }

        return baseDelta + policyDelta;
    }
}