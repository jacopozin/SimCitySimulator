# Grid and Cell Responsibilities

## Grid Responsibilities

### Responsibilities
1. Create and maintain the grid object (matrix of cells).
2. Insert elements into the grid.
3. Remove elements from the grid.
4. Validate coordinates and enforce bounds checking.
5. Retrieve information about selected cell.
6. Retrieve information about neighboring cells.
7. Reset the grid object to its initial empty state

### Design Role
`Grid` manages cells and their spatial organization.  
It is responsible for coordinating placement and enforcing spatial consistency across the entire grid.

---

## Cell Responsibilities

### Responsibilities
1. Create the cell object and store its coordinates.
2. Contain a `CityElement`.

### Design Role
`Cell` is a lightweight mutable container that represents a single position in the grid.  
It only manages its own internal state and does not contain global spatial logic.

---

## Design Rationale
Coordinate validation and spatial consistency are centralized inside `Grid`, which acts as the single source of truth for the grid structure.

This decision ensures a clear separation of concerns:
- `Grid` handles spatial coordination, placement rules, and validation
- `Cell` is responsible only for storing local state (coordinates and content)

This design avoids distributing spatial logic across multiple components and keeps responsibilities well-defined and localized.

---

## Advantages

### Conceptual Advantages
- Clear mental model of the system:
    - `Grid` represents the spatial environment
    - `Cell` represents a single position within that environment
- Easier reasoning about responsibilities and interactions
- Strong separation between coordination logic and data storage

### Practical Advantages
- Centralized validation logic inside `Grid` reduces duplication
- Easier testing, since spatial rules are not spread across multiple classes
- Simplified debugging due to a single source of truth
- Improved maintainability and extensibility of the grid system

