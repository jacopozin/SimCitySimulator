package org.example.grid.element;

/**
 * Classe abstract da estendere per creare Element
 */
public abstract class CityElement implements ICityElement {

    private final int baseCost;
    private final int basePopulation;
    private final float basePollution;
    private final float baseHappiness;

    private final int budgetDelta;
    private final int populationDelta;
    private final float pollutionDelta;
    private final float happinessDelta;

    protected CityElement(int baseCost, int basePopulation, float basePollution, float baseHappiness, int budgetDelta, int populationDelta, float pollutionDelta, float happinessDelta){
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
    public int getBasePopulation(){
        return this.basePopulation;
    }

    @Override
    public float getBasePollution(){
        return this.basePollution;
    }

    @Override
    public float getBaseHappiness(){
        return this.baseHappiness;
    }

    @Override
    public int getBudgetDelta(){
        return this.budgetDelta;
    }

    @Override
    public int getPopulationDelta(){
        return this.populationDelta;
    }

    @Override
    public float getPollutionDelta(){
        return this.pollutionDelta;
    }

    @Override
    public float getHappinessDelta(){ return this.happinessDelta; }
}