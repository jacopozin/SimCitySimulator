package org.example.grid_and_cell.elements.infrastructure;

import org.example.grid_and_cell.elements.ICityElement;

/**
 * Classe abstract da estendere per creare Element che non necessitano di tener traccia delle persone al loro interno </br>
 * es.: {@link Park}, {@link Road}
 */
public abstract class Infrastructure implements ICityElement {

    private String name;
    private float cost;
    //private int capacity;

    private float budget = 0;
    private float population = 0;
    private float happiness = 0;
    private float pollution = 0;

    public Infrastructure(String name, float cost, float... indicators){
        this(name, cost);
        this.budget = indicators[0];
        this.pollution = indicators[1];
        this.happiness = indicators[2];
        this.pollution = indicators[3];
    }

    public Infrastructure(String name, float cost) {
        this.name = name;
        this.cost = cost;
    }

    @Override
    public String getName(){
        return this.name;
    }

    @Override
    public float getCost() {
        return this.cost;
    }

    @Override
    public float getBudgetDelta(){
        return this.budget;
    }

    @Override
    public float getPopulationDelta(){
        return this.population;
    }

    @Override
    public float getHappinessDelta(){
        return this.happiness;
    }

    @Override
    public float getPollutionDelta(){
        return this.pollution;
    }
}
