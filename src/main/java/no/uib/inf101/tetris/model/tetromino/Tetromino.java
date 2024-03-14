package no.uib.inf101.tetris.model.tetromino;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;


public class Tetromino implements Iterable<GridCell<Character>>{
  private char symbol;
  private boolean[][] shape;
  private CellPosition position;

  public Tetromino(char symbol, boolean[][] shape, CellPosition position) {
    this.symbol = symbol;
    this.shape = shape;
    this.position = position;
  } 

  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }

    if (o == null || getClass() != o.getClass()) {
      return false;
    }

    Tetromino other = (Tetromino) o;

    return symbol == other.symbol && Arrays.deepEquals(shape, other.shape) && Objects.equals(position, other.position);
  }

  public int hashCode() {
    return Objects.hash(symbol, Arrays.deepHashCode(shape), position);
  }

  public static Tetromino newTetromino(char symbol) {
    boolean[][] shape = switch(symbol) {
      case 'L' -> new boolean[][] {
        {false, false, false},
        {true, true, true},
        {true, false, false}
      };

      case 'J' -> new boolean[][] {
        {false, false, false},
        {true, true, true},
        {false, false, true}
      };

      case 'S' -> new boolean[][] {
        {false, false, false},
        {false, true, true},
        {true, true, false}
      };

      case 'Z' -> new boolean[][] {
        {false, false, false},
        {true, true, false},
        {false, true, true}
      };

      case 'T' -> new boolean[][] {
        {false, false, false},
        {true, true, true},
        {false, true, false}
      };

      case 'I' -> new boolean[][] {
        {false, false, false, false},
        {true, true, true, true},
        {false, false, false, false},
        {false, false, false, false}
      };

      case 'O' -> new boolean[][] {
        {false, false, false, false},
        {false, true, true, false},
        {false, true, true, false},
        {false, false, false, false}
      };

      default -> 
        throw new IllegalArgumentException("Ukjent Tetromino-symbol: " + symbol);
    };

    CellPosition position = new CellPosition(0, 0);

    switch(symbol) {
      case 'L': 
        return new Tetromino(symbol, shape, position);
      case 'J':
        return new Tetromino(symbol, shape, position);
      case 'S': 
        return new Tetromino(symbol, shape, position);
      case 'Z': 
        return new Tetromino(symbol, shape, position);
      case 'T': 
        return new Tetromino(symbol, shape, position);
      case 'I': 
        return new Tetromino(symbol, shape, position);
      case 'O': 
        return new Tetromino(symbol, shape, position);
      default:
        throw new IllegalArgumentException("Ukjent Tetromino-symbol: " + symbol);
    }

  }

  public Tetromino shiftedBy(int deltaRow, int deltaCol){
    CellPosition newPosition = new CellPosition(position.row() + deltaRow, position.col() + deltaCol);
    return new Tetromino(symbol, shape, newPosition);
  }

  public Tetromino shiftedToTopCenterOf(GridDimension gd) {
    int centerCol = gd.cols() / 2 - shape[0].length / 2;
    return shiftedBy(-1, centerCol);
  }

  @Override
  public Iterator<GridCell<Character>> iterator() {
    ArrayList<GridCell<Character>> cells = new ArrayList<>();

    for (int row = 0; row < shape.length; row++) {
      for (int col = 0; col < shape[0].length; col++) {
        if (shape[row][col]) {
          CellPosition pos = new CellPosition(row + position.row(), col + position.col());
          cells.add(new GridCell<Character>(pos, Character.valueOf(symbol)));
        }
      }
    }

    return cells.iterator();
  }

  public Tetromino rotatedCopy(){
    int rows = shape.length;
    int cols = shape[0].length;
    boolean[][] rotatedShape = new boolean[cols][rows];

    for (int row = 0; row < rows; row++) {
      for (int col = 0; col <cols; col++) {
        int oldRow = col;
        int oldCol = rows - 1 - row;
        rotatedShape[row][col] = shape[oldRow][oldCol];
      
      }
    }

    Tetromino rotatedTetro = new Tetromino(symbol, rotatedShape, position);

    return rotatedTetro;
  }
}
