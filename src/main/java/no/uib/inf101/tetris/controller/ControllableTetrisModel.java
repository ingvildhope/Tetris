package no.uib.inf101.tetris.controller;

import no.uib.inf101.tetris.model.GameState;

public interface ControllableTetrisModel {

  /**
   * Moves the Tetromino 
   * 
   * @param deltaRow
   * @param deltaCol
   * @return true if the Tetromino moves, otherwise false
   */
  boolean moveTetromino(int deltaRow, int deltaCol);

  /**
   * Rotates the Tetromino
   * 
   * @return true if the Tetromino rotates, otherwise false
   */
  boolean rotateTetromino();

  /**
   * Drops the Tetromino to the lowest row available
   */
  void dropTetromino();

  /**
   * 
   * @return a GameState object
   */
  GameState getGameState();
}
