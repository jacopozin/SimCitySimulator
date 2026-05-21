package org.example.grid_and_cell.elements.building;

import org.example.grid_and_cell.elements.ICityElement;

/**
 * Classe abstract da estendere per creare Element che prevedono la presenza di persone al loro interno </br>
 * es.: {@link Commercial}, {@link Industrial}, {@link Residential}
 */
public abstract class Building implements ICityElement {

    private String name;
    private float cost;
    private int capacity;

    private float budget = 0;
    private float population = 0;
    private float happiness = 0;
    private float pollution = 0;

    public Building(String name, float cost, int capacity, float... indicators){
        this(name, cost, capacity);
        this.budget = indicators[0];
        this.pollution = indicators[1];
        this.happiness = indicators[2];
        this.pollution = indicators[3];
    }

    public Building(String name, float cost, int capacity) {
        this.name = name;
        this.cost = cost;
        this.capacity = capacity;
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

    /**
     * Ritorna gli "abitanti" del building
     */
    public int getCapacity() {
        return this.capacity;
    }
}
