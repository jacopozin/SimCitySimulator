package org.example.model.city;

import org.example.enums.PolicyType;
import org.example.model.grid.Grid;
import org.example.model.policy.Policy;

public interface ICity {

    CityState getCityState();

    Grid getGrid();

    Policy getActivePolicy();

    void switchPolicyTo(PolicyType type);
}