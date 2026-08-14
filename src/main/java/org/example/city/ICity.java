package org.example.city;

import org.example.enums.PolicyType;
import org.example.grid.Grid;
import org.example.policy.Policy;

public interface ICity {

    CityState getCityState();

    Grid getGrid();

    Policy getActivePolicy();

    void switchPolicyTo(PolicyType type);
}