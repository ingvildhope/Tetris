package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import model.tetromino.PatternedTetrominoFactory;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
//import no.uib.inf101.tetris.controller.ControllableTetrisModel;
import no.uib.inf101.tetris.model.TetrisBoard;
import no.uib.inf101.tetris.model.TetrisModel;
import no.uib.inf101.tetris.model.tetromino.Tetromino;
//import no.uib.inf101.tetris.model.tetromino.Tetromino;
import no.uib.inf101.tetris.model.tetromino.TetrominoFactory;
import no.uib.inf101.tetris.view.ViewableTetrisModel;

public class TestTetrisModel {
  @Test
  public void initialPositionOfO() {
    TetrisBoard board = new TetrisBoard(20, 10);
    TetrominoFactory factory = new PatternedTetrominoFactory("O");
    ViewableTetrisModel model = new TetrisModel(board, factory);

    List<GridCell<Character>> tetroCells = new ArrayList<>();
    for (GridCell<Character> gc : model.getFallingTiles()) {
      tetroCells.add(gc);
    }

    assertEquals(4, tetroCells.size());
    assertTrue(tetroCells.contains(new GridCell<>(new CellPosition(0, 4), 'O')));
    assertTrue(tetroCells.contains(new GridCell<>(new CellPosition(0, 5), 'O')));
    assertTrue(tetroCells.contains(new GridCell<>(new CellPosition(1, 4), 'O')));
    assertTrue(tetroCells.contains(new GridCell<>(new CellPosition(1, 5), 'O')));
  }

  @Test
  public void initialPositionOfI() {
    TetrisBoard board = new TetrisBoard(20, 10);
    TetrominoFactory factory = new PatternedTetrominoFactory("I");
    ViewableTetrisModel model = new TetrisModel(board, factory);

    List<GridCell<Character>> tetroCells = new ArrayList<>();
    for (GridCell<Character> gc : model.getFallingTiles()) {
      tetroCells.add(gc);
    }

    assertEquals(4, tetroCells.size());
    assertTrue(tetroCells.contains(new GridCell<>(new CellPosition(0, 3), 'I')));
    assertTrue(tetroCells.contains(new GridCell<>(new CellPosition(0, 4), 'I')));
    assertTrue(tetroCells.contains(new GridCell<>(new CellPosition(0, 5), 'I')));
    assertTrue(tetroCells.contains(new GridCell<>(new CellPosition(0, 6), 'I')));
  }

  @Test
  public void testRotateTetrominoTShape() {
    CellPosition position = new CellPosition(0, 0);
    boolean[][] tShape = {
      {false, false, false},
      {true, true, true},
      {false, true, false}
    };
    Tetromino tTetromino = new Tetromino('T', tShape, position);

    Tetromino rotatedTetromino = tTetromino.rotatedCopy();

    boolean[][] expectedRotatedTShape = {
      {false, true, false},
      {false, true, true},
      {false, true, false}
    };
    Tetromino expectedTetromino = new Tetromino('T', expectedRotatedTShape, position);
    assertEquals(expectedTetromino, rotatedTetromino);
  }

  @Test
  public void testRotateTetrominoOShape() {
    CellPosition position = new CellPosition(0, 0);
    boolean[][] oShape = {
      {false, false, false, false},
      {false, true, true, false},
      {false, true, true, false},
      {false, false, false, false}
    };
    Tetromino oTetromino = new Tetromino('O', oShape, position);

    Tetromino rotatedTetromino = oTetromino.rotatedCopy();

    boolean[][] expectedRotatedOShape = {
      {false, false, false, false},
      {false, true, true, false},
      {false, true, true, false},
      {false, false, false, false}
    };
    Tetromino expectedTetromino = new Tetromino('O', expectedRotatedOShape, position);
    assertEquals(expectedTetromino, rotatedTetromino);
  }

  @Test
  public void testDropTetromino(){
    TetrisBoard board = new TetrisBoard(19, 9);
    TetrominoFactory factory = new PatternedTetrominoFactory("T");
    TetrisModel model = new TetrisModel(board, factory);

    //CellPosition position = new CellPosition(0, 0);
    CellPosition dropPosition = new CellPosition(19, 0);
    boolean[][] tShape = {
      {false, false, false},
      {true, true, true},
      {false, true, false}
    };

    //Tetromino tetro = new Tetromino('T', tShape, position);
    Tetromino droppedTetro = new Tetromino('T', tShape, dropPosition);
    model.dropTetromino();
    List<CellPosition> cells = new ArrayList<>();
    List<CellPosition> tiles = new ArrayList<>();

    boolean val = true;
    for (GridCell<Character> tile: droppedTetro) {
      tiles.add(tile.pos());
    }

    for (GridCell<Character> cell: model.getFallingTiles()) {
      
      cells.add(cell.pos());
      if (!tiles.contains(cell.pos())) {
        //assertFalse(false);
        val = false;
        break;
      }
    
    }

    assertTrue(val);
  }
}