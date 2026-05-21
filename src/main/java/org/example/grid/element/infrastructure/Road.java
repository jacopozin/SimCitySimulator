<<<<<<< HEAD:src/main/java/org/example/grid/element/infrastructure/Road.java
package org.example.grid.element.infrastructure;

public class Road extends Infrastructure {
=======
package grid_and_cell.elements.infrastructure;

import grid_and_cell.elements.AbstractCityElement;

public class Road extends AbstractCityElement.Infrastructure {
>>>>>>> main:org/example/grid_and_cell/elements/infrastructure/Road.java

    public Road(float cost) {
        super("Road", cost);
    }

    @Override
    public String getDescription() {
        return "Road infrastructure";
    }
}
