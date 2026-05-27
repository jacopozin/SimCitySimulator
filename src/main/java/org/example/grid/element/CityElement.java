package org.example.grid.element;

/**
 * Classe abstract da estendere per creare Element
 */
public abstract class CityElement implements ICityElement {

    private String name;
    private float cost;
    private int capacity;
    private float budget = 0;
    private float population = 0;
    private float happiness = 0;
    private float pollution = 0;

    protected CityElement(Builder builder){
        this(builder.name, builder.cost, builder.capacity, builder.budget, builder.population, builder.happiness, builder.pollution);
    }

    protected CityElement(String name, float cost, float budget, float population, float happiness, float pollution){
        this(name, cost, 0, budget, population, happiness, pollution);
    }

    protected CityElement(String name, float cost, int capacity, float budget, float population, float happiness, float pollution){
        this(name, cost, capacity);
        this.budget = budget;
        this.population = population;
        this.happiness = happiness;
        this.pollution = pollution;
    }

    private CityElement(String name, float cost, int capacity){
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
    public int getCapacity(){
        return this.capacity;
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

    public static class Builder{

        private final String name;
        private float cost;
        private final int capacity;
        private float budget = 0;
        private float population = 0;
        private float happiness = 0;
        private float pollution = 0;

        public Builder(String name, float cost, int capacity){
            this.name = name;
            this.cost = cost;
            this.capacity = capacity;
        }

        public Builder cost(float cost){
            this.cost = cost;
            return this;
        }

        public Builder budget(float budget){
            this.budget = budget;
            return this;
        }

        public Builder population(float population){
            this.population = population;
            return this;
        }

        public Builder happiness(float happiness){
            this.happiness = happiness;
            return this;
        }
        public Builder pollution(float pollution) {
            this.pollution = pollution;
            return this;
        }
    }
}