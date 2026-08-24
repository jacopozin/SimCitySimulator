package org.example.helpers;

import org.example.enums.PolicyType;

/**
 * Classe helper/DTO contenente le metriche rilevanti che possono cambiare con l'avanzare del tick
 */
public record Snapshot(int budget,
                       int population,
                       int pollution,
                       int happiness,
                       int currentTick,
                       PolicyType activePolicyType
) { }