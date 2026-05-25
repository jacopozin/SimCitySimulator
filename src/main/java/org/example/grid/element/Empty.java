package org.example.grid.element;

public class Empty implements ICityElement{

    public static final Empty EMPTY = new Empty();

    private Empty(){

    }

    @Override
    public String getName() {
        return "Empty";
    }

    @Override
    public float getCost() {
        return 0;
    }

    @Override
    public String getDescription() {
        return "Empty";
    }

    @Override
    public float getBudgetDelta() {
        return 0;
    }

    @Override
    public float getPopulationDelta() {
        return 0;
    }

    @Override
    public float getHappinessDelta() {
        return 0;
    }

    @Override
    public float getPollutionDelta() {
        return 0;
    }
}
