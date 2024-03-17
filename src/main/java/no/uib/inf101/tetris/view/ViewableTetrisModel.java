package no.uib.inf101.tetris.view;

import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.tetris.model.GameState;

/**
 * Interface for accessing data needed by the Tetris view.
 */
public interface ViewableTetrisModel {
  /** 
   * Retrieves the dimension of the Tetris board.
   * 
   * @return The dimension of the Tetris board.
   */
  GridDimension getDimension();

  /**
   * Retrieves an iterable object that iterates over all tiles in the Tetris board.
   * 
   * @return An iterable object that iterates over all tiles in the Tetris board.
   */
  Iterable<GridCell<Character>> getTilesOnBoard();

  /**
   * Retrieves an iterable object that iterates over the falling tiles.
   * 
   * @return An iterabke object that iterates over the falling tiles.
   */
  Iterable<GridCell<Character>> getFallingTiles();

  /**
   * Retrieves the current game state.
   * 
   * @return The current game state.
   */
  GameState getGameState();
}
