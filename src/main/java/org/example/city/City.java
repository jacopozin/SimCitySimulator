package org.example.city;

import org.example.enums.PolicyType;
import org.example.grid.Grid;
import org.example.policy.Policy;
import org.example.policy.PolicyFactory;

import java.util.Objects;

public class City implements ICity {

    private final CityState cityState;
    private final Grid grid;
    private Policy activePolicy;

    public City(CityState cityState, Grid grid) {
        this.cityState = Objects.requireNonNull(
                cityState,
                "CityState cannot be null"
        );

        this.grid = Objects.requireNonNull(
                grid,
                "Grid cannot be null"
        );

        PolicyFactory policyFactory = new PolicyFactory();
        this.activePolicy = policyFactory.create(PolicyType.NONE);
    }

    @Override
    public CityState getCityState() {
        return cityState;
    }

    @Override
    public Grid getGrid() {
        return grid;
    }

    @Override
    public Policy getActivePolicy() {
        return activePolicy;
    }

    @Override
    public void switchPolicyTo(PolicyType type) {
        PolicyFactory policyFactory = new PolicyFactory();
        this.activePolicy = policyFactory.create(type);
    }
}