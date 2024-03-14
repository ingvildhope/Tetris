package no.uib.inf101.tetris.model;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;
//import no.uib.inf101.grid.GridDimension;

public class TetrisBoard extends Grid<Character> {

    public TetrisBoard(int rows, int cols) {
        super(rows, cols, '-');
    }

    public String prettyString() {
        String output = "";

        for (int row = 0; row < rows(); row++) {
            for (int col = 0; col < cols(); col++) {
                output += (get(new CellPosition(row, col)));
            }

            output += "\n";
        }

        return output.trim();
    }
}
