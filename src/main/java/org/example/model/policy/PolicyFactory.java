package org.example.model.policy;

import org.example.enums.PolicyType;

import java.util.Objects;

/**
 * Crea la policy corrispondente al tipo richiesto
 */
public final class PolicyFactory {

    public PolicyFactory() { }

    public static Policy create(PolicyType type) {
        Objects.requireNonNull(
                type,
                "Policy type cannot be null"
        );

        return switch (type) {
            case NONE -> new NonePolicy();
            case ENVIRONMENTAL -> new EnvironmentalPolicy();
            case INDUSTRIAL -> new IndustrialPolicy();
        };
    }
}