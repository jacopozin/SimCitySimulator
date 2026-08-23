package org.example.model.grid;

import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.exceptions.InvalidPositionException;
import org.example.model.grid.element.ICityElement;

import java.util.ArrayList;
import java.util.List;

public class Grid {

    /*
     * La dimensione della Grid è fissa per tutta la simulazione.
     *
     * Non essendo prevista dalla consegna una Grid configurabile,
     * manteniamo una sola dimensione standard.
     */
    public static final int SIZE = 20;

    private final Cell[][] cells;

    public Grid() {
        this.cells = new Cell[SIZE][SIZE];
        populateGrid();
    }

    private void populateGrid() {
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                this.cells[x][y] = new Cell(x, y);
            }
        }
    }

    public int getWidth() {
        return SIZE;
    }

    public int getHeight() {
        return SIZE;
    }

    public Cell getCellAt(int x, int y)
            throws InvalidPositionException {

        if (!isValidPosition(x, y)) {
            throw new InvalidPositionException();
        }

        return cells[x][y];
    }

    public List<ICityElement> getAllElements() {

        List<ICityElement> result = new ArrayList<>();

        for (Cell cell : getAllCells()) {
            if (!cell.isEmpty()) {
                result.add(cell.getElement());
            }
        }

        return result;
    }

    public List<Cell> getAllCells() {

        List<Cell> result = new ArrayList<>();

        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                result.add(cells[x][y]);
            }
        }

        return result;
    }

    public List<Cell> getOccupiedCells() {

        List<Cell> result = new ArrayList<>();

        for (Cell cell : getAllCells()) {
            if (!cell.isEmpty()) {
                result.add(cell);
            }
        }

        return result;
    }

    public List<ICityElement> getNearbyElements(
            int x,
            int y
    ) throws InvalidPositionException {

        List<ICityElement> result = new ArrayList<>();

        for (Cell cell : getNearbyCells(x, y)) {
            if (!cell.isEmpty()) {
                result.add(cell.getElement());
            }
        }

        return result;
    }

    public List<Cell> getNearbyCells(
            int x,
            int y
    ) throws InvalidPositionException {

        if (!isValidPosition(x, y)) {
            throw new InvalidPositionException();
        }

        List<Cell> result = new ArrayList<>();

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {

                if (dx == 0 && dy == 0) {
                    continue;
                }

                int nearbyX = x + dx;
                int nearbyY = y + dy;

                if (isValidPosition(nearbyX, nearbyY)) {
                    result.add(cells[nearbyX][nearbyY]);
                }
            }
        }

        return result;
    }

    public boolean isValidPosition(int x, int y) {
        return x >= 0
                && x < SIZE
                && y >= 0
                && y < SIZE;
    }

    public boolean isCellAvailable(
            int x,
            int y
    ) throws InvalidPositionException {

        return getCellAt(x, y).isEmpty();
    }

    public void placeElement(
            int x,
            int y,
            ICityElement element
    ) throws InvalidPositionException,
            CellAlreadyOccupiedException {

        getCellAt(x, y).setElement(element);
    }

    public void reset() {
        populateGrid();
    }

}