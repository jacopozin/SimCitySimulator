package org.example.enums;

public enum PolicyType {

    NONE("No Active Policy"),
    ENVIRONMENTAL("Environmental Policy"),
    INDUSTRIAL("Industrial Policy");

    private final String name;

    PolicyType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
