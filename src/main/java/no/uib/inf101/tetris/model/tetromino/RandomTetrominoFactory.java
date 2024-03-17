package no.uib.inf101.tetris.model.tetromino;

import java.util.Random;

/**
 * Generates random Tetromino shapes for the game.
 */
public class RandomTetrominoFactory implements TetrominoFactory{
  private static final String TETROMINOES = "LJSZTIO";
  private final Random random = new Random();

  @Override
  public Tetromino getNext() {
    char symbol = TETROMINOES.charAt(random.nextInt(TETROMINOES.length())); 
    return Tetromino.newTetromino(symbol);
  }
}
