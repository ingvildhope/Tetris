package no.uib.inf101.tetris.model.tetromino;

/**
 * A factory to create new Tetrominos.
 */
public interface TetrominoFactory {
  
  /**
   * Gets the next Tetromino in the sequence.
   * 
   * @return The next Tetromino.
   */
  Tetromino getNext();

}
