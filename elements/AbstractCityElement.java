package org.example.elements;

import org.example.IndicatorType;
import org.example.effects.Effect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.example.elements.building.*;
import org.example.elements.infrastructure.*;

public abstract class AbstractCityElement {

    protected String name;
    private float cost;
    private List<Effect> effectList = new ArrayList<>();

    // Private perche' deve essere solo usata internamente per creare gli Element base (Building, Infrastructure)
    private AbstractCityElement(String name, float cost){
        this.name = name;
        this.cost = cost;
    }

    // Private perche' deve essere solo usata internamente per creare gli Element base (Building, Infrastructure)
    private AbstractCityElement(String name, float cost, List<Effect> effectList){
        this(name, cost);
        // Si potrebbe lanciare un'exception se il parametro passato e' null
        if(effectList != null) this.effectList = effectList;
    }

    /**
     * Ritorna il nome dell'element
     */
    public String getName(){
        return this.name;
    }

    /**
     * Ritorna una copia del costo di costruzione di questo Element
     */
    public float getCost() {
        return this.cost;
    }

    /**
     * Ritorna una "copia" della lista degli effetti di questo Element. La lista non puo' essere nulla ma puo' essere
     * vuota, dato che viene inizializzata a priori. La "copia" non e' modificabile; se si intende fare modifiche alla
     * lista {@code effectList}, vanno usati metodi specifici
     */
    public final List<Effect> getEffects(){
        return Collections.unmodifiableList(this.effectList);
    }

    /**
     * Ritorna una LISTA di effetti per questo Element in base all'IndicatorType specificato. E' una lista per poter
     * permettere all'Element di avere Effect con IndicatorType duplici, es.: 2 Effect entrambi aventi
     * IndicatorType.POLLUTION
     */
    protected List<Effect> findEffects(IndicatorType indicator) {
        return effectList.stream()
                .filter(e -> e.indicator() == indicator)
                .toList();
    }

    /**
     * Ritorna una descrizione dell'Element. Va implementato per ciascuna classe figlia, in quanto abstract
     */
    public abstract String getDescription();

    /**
     * Classe statica da estendere per creare Element che prevedono la presenza di persone al loro interno </br>
     * es.: {@link Commercial}, {@link Industrial}, {@link Residential}
     */
    public abstract static class Building extends AbstractCityElement{

        protected int capacity;

        public Building(String name, float cost, List<Effect> effectList, int capacity) {
            super(name, cost, effectList);
            this.capacity = capacity;
        }

        public Building(String name, float cost, int people){
            this(name, cost, List.of(), people);
        }

        /**
         * Ritorna gli "abitanti" del building
         */
        public int getCapacity() {
            return this.capacity;
        }
    }

    /**
     * Classe statica da estendere per creare Element che non necessitano di tener traccia delle persone al loro interno </br>
     * es.: {@link Park}, {@link Road}
     */
    public abstract static class Infrastructure extends AbstractCityElement{

        public Infrastructure(String name, float cost, List<Effect> effectList){
            super(name, cost, effectList);
        }

        /**
         * Costruttore per infrastructure che non creano Effect
         * es.: {@link Road}
         */
        public Infrastructure(String name, float cost) {
            super(name, cost);
        }
    }
}


