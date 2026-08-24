package org.example.helpers;

/**
 * Rappresentazione serializzabile del CityState, contiene solo dati e nessuna logica di dominio
 */
public record CityStateDTO(int budget, int population, int pollution, int happiness, int currentTick) { }