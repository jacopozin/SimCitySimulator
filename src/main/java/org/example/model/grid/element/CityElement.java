package org.example.model.grid.element;

/**
 * Classe abstract da estendere per creare Element
 */
public abstract class CityElement implements ICityElement {

    private final int baseCost;
    private final int basePopulation;
    private final int basePollution;
    private final int baseHappiness;

    private final int budgetDelta;
    private final int populationDelta;
    private final int pollutionDelta;
    private final int happinessDelta;

    protected CityElement(
            int baseCost,
            int basePopulation,
            int basePollution,
            int baseHappiness,
            int budgetDelta,
            int populationDelta,
            int pollutionDelta,
            int happinessDelta
    ) {
        this.baseCost = baseCost;
        this.basePopulation = basePopulation;
        this.basePollution = basePollution;
        this.baseHappiness = baseHappiness;

        this.budgetDelta = budgetDelta;
        this.populationDelta = populationDelta;
        this.pollutionDelta = pollutionDelta;
        this.happinessDelta = happinessDelta;
    }

    @Override
    public int getBaseCost() {
        return this.baseCost;
    }

    @Override
    public int getBasePopulation() {
        return this.basePopulation;
    }

    @Override
    public int getBasePollution() {
        return this.basePollution;
    }

    @Override
    public int getBaseHappiness() {
        return this.baseHappiness;
    }

    @Override
    public int getBudgetDelta() {
        return this.budgetDelta;
    }

    @Override
    public int getPopulationDelta() {
        return this.populationDelta;
    }

    @Override
    public int getPollutionDelta() {
        return this.pollutionDelta;
    }

    @Override
    public int getHappinessDelta() {
        return this.happinessDelta;
    }
}