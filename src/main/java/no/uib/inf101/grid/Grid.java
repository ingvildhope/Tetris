package no.uib.inf101.grid;

import java.util.ArrayList;
//import java.util.List;
import java.util.Iterator;

public class Grid<E> implements IGrid<E> {
    private E[][] grid;
    private int rows;
    private int cols;

    @SuppressWarnings("unchecked")
    public Grid(int rows, int cols) {
        this.grid = (E[][]) new Object[rows][cols];
        this.rows = rows;
        this.cols = cols;

    }

    public Grid(int rows, int cols, E value) {
        this(rows, cols);
        initializeBoard(rows, cols, value);
    }

    private void initializeBoard(int rows, int cols, E value){
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                CellPosition pos = new CellPosition(row, col);
                set(pos, value);
            }
        }
    }

    @Override
    public void set(CellPosition pos, E value) {
        int row = pos.row();
        int col = pos.col();

        grid[row][col] = value;
    }

    @Override
    public boolean positionIsOnGrid(CellPosition pos) {
        for (int row = 0; row < rows(); row++) {
            for (int col = 0; col < cols(); col++) {
                if (row == pos.row() && col == pos.col()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public Iterator<GridCell<E>> iterator() {
        ArrayList<GridCell<E>> gridValues = new ArrayList<>();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                CellPosition pos = new CellPosition(row, col);
                E value = grid[row][col];
                gridValues.add(new GridCell<E>(pos, value));
            }
        }
        return gridValues.iterator();
    }

    @Override
    public E get(CellPosition pos) {
        int row = pos.row();
        int col = pos.col();

        return grid[row][col];
    }

    @Override
    public int rows() {
        return grid.length;
    }

    @Override
    public int cols() {
        return grid[0].length;
    }
}