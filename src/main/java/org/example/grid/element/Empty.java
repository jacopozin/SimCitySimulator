package org.example.grid.element;

public class Empty implements ICityElement{

    public static final Empty EMPTY = new Empty();

    // Si potrebbe usare uno dei parametri sotto per identificare che si sta lavorando con un Element EMPTY, al posto
    // di avere un'intera classe a parte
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
