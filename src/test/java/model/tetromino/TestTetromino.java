package model.tetromino;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;
import no.uib.inf101.grid.GridCell;
//import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.tetris.model.tetromino.Tetromino;

public class TestTetromino {
  @Test
  public void testHashCodeAndEquals() {
    Tetromino t1 = Tetromino.newTetromino('T');
    Tetromino t2 = Tetromino.newTetromino('T');
    Tetromino t3 = Tetromino.newTetromino('T').shiftedBy(1, 0);
    Tetromino s1 = Tetromino.newTetromino('S');
    Tetromino s2 = Tetromino.newTetromino('S').shiftedBy(0, 0);

    assertEquals(t1, t2);
    assertEquals(s1, s2);
    assertEquals(t1.hashCode(), t2.hashCode());
    assertEquals(s1.hashCode(), s2.hashCode());
    assertNotEquals(t1, t3);
    assertNotEquals(t1, s1);
  }

  @Test
  public void tetrominoIterationOfT() {
    // Create a standard 'T' tetromino placed at (10, 100) to test
    Tetromino tetro = Tetromino.newTetromino('T');
    tetro = tetro.shiftedBy(10, 100);

    // Collect which objects are iterated through
    List<GridCell<Character>> objs = new ArrayList<>();
    for (GridCell<Character> gc : tetro) {
      objs.add(gc);
    }

    // Check that we got the expected GridCell objects
    assertEquals(4, objs.size());
    assertTrue(objs.contains(new GridCell<>(new CellPosition(11, 100), 'T')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(11, 101), 'T')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(11, 102), 'T')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(12, 101), 'T')));
  }

  @Test
  public void tetrominoIterationOfS() {
    // Create a standard 'S' tetromino placed at (10, 100) to test
    Tetromino tetro = Tetromino.newTetromino('S');
    tetro = tetro.shiftedBy(10, 100);

    // Collect which objects are iterated through
    List<GridCell<Character>> objs = new ArrayList<>();
    for (GridCell<Character> gc : tetro) {
      objs.add(gc);
    }

    // Check that we got the expected GridCell objects
    assertEquals(4, objs.size());
    assertTrue(objs.contains(new GridCell<>(new CellPosition(11, 101), 'S')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(11, 102), 'S')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(12, 100), 'S')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(12, 101), 'S')));
  }

  @Test
  public void doubleMove() {
    Tetromino t1 = Tetromino.newTetromino('T');
    t1 = t1.shiftedBy(10, 5);
    t1 = t1.shiftedBy(10, 5);

    Tetromino t2 = Tetromino.newTetromino('T');
    t2 = t2.shiftedBy(20, 10);

    assertEquals(t1, t2);
  }

  @SuppressWarnings({ "rawtypes", "unchecked" })
  @Test
  public <E> void testShiftedToTopCenterOf() {
    Grid<E> gd1 = new Grid<E>(9, 9);
    Grid<E> gd2 = new Grid<E>(10, 10);
    Tetromino t1 = Tetromino.newTetromino('L').shiftedToTopCenterOf(gd1);
    Tetromino t2 = Tetromino.newTetromino('I').shiftedToTopCenterOf(gd2);
    Tetromino t3 = Tetromino.newTetromino('L').shiftedToTopCenterOf(gd2);
    Tetromino t4 = Tetromino.newTetromino('I').shiftedToTopCenterOf(gd1);
    CellPosition pos1 = new CellPosition(0, 3);
    CellPosition pos2 = new CellPosition(0, 3);
    CellPosition pos3 = new CellPosition(0, 4);
    CellPosition pos4 = new CellPosition(0, 2);
    //GridCell gc1 = new GridCell<E>(pos1, 'L');

    List<GridCell<Character>> objs1 = new ArrayList<>();
    for (GridCell<Character> gc1 : t1) {
      objs1.add(gc1);
    }
    List<GridCell<Character>> objs2 = new ArrayList<>();
    for (GridCell<Character> gc2 : t2) {
      objs2.add(gc2);
    }
    List<GridCell<Character>> objs3 = new ArrayList<>();
    for (GridCell<Character> gc3 : t3) {
      objs3.add(gc3);
    }
    List<GridCell<Character>> objs4 = new ArrayList<>();
    for (GridCell<Character> gc4 : t4) {
      objs4.add(gc4);
    }
   
    assertEquals(objs1.get(0), new GridCell(pos1, 'L'));
    assertEquals(objs2.get(0), new GridCell(pos2, 'I'));
    assertEquals(objs3.get(0), new GridCell(pos3, 'L'));
    assertEquals(objs4.get(0), new GridCell(pos4, 'I'));
  }

  @Test
    public void testRotateTetrominoT() {
      // Opprett en T-brikke
      CellPosition position = new CellPosition(0, 0);
      boolean[][] shape = {
        {false, false, false},
        {true, true, true},
        {false, true, false}
      };
      Tetromino tTetromino = new Tetromino('T', shape, position);

      // Roter T-brikken med klokken en gang
      Tetromino rotatedTetromino = tTetromino.rotatedCopy();

      // Forventet resultat etter en rotasjon
      boolean[][] expectedShape = {
        {false, true, false},
        {false, true, true},
        {false, true, false}
      };
      Tetromino expectedTetromino = new Tetromino('T', expectedShape, position);
      // Sammenlign den roterte brikken med forventet resultat
      assertEquals(expectedTetromino, rotatedTetromino);
    }
}
