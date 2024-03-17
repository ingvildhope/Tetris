package no.uib.inf101.tetris.model;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;

/**
 * Represents the Tetris game board where Tetrominos are placed and moved.
 * Extends the Grid class with the type Character.
 */
public class TetrisBoard extends Grid<Character> {
  private int rows;
  private int cols;

  /**
   * Constructs a TetrisBoard object with the specified number of rows and columns.
   * Initializes the grid with empty cells represented by '-' character.
   * 
   * @param rows The number of rows in the Tetris board.
   * @param cols The number of columns in the Tetris board.
   */
  public TetrisBoard(int rows, int cols) {
    super(rows, cols, '-');
    this.rows = rows;
    this.cols = cols;
  }

  /**
   * Generates a readable representation of the Tetris board.
   * 
   * @return A string representation of the Tetris board.
   */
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

  private boolean isRowFull(int row) {
    for (int col = 0; col < cols; col++) {
      if (get(new CellPosition(row, col)) == '-') {
        return false;
      }
    }
    return true;
  }

  private void setRow(int row, char value) {
    for (int col = 0; col < cols; col++) {
      set(new CellPosition(row, col), value);
    }
  }

  private void copyRow(int srcRow, int destRow) {
    for (int col = 0; col < cols; col++) {
      CellPosition srcPos = new CellPosition(srcRow, col);
      CellPosition destPos = new CellPosition(destRow, col);
      set(destPos, get(srcPos));
    }
  }

  /**
   * Removes any full rows from the Tetris board and shifts rows above down.
   * 
   * @return The number of full rows removed.
   */
  public int removeFullRows() {
    int a = rows - 1;
    int b = rows - 1;
    int fullRows = 0;

    while (a >= 0) {
      while (b >= 0 && isRowFull(b)) {
        fullRows++;
        b--;
      }
      if (b >= 0) {
        copyRow(b, a);
      } else {
        setRow(a, '-');
      }
      a--;
      b--;
    }
    return fullRows;
  }
}
