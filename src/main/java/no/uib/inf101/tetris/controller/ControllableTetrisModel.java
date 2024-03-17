package no.uib.inf101.tetris.controller;

import no.uib.inf101.tetris.model.GameState;
import no.uib.inf101.tetris.model.TetrisBoard;

/**
 * Defines methods to control the game and the Tetrominos.
 */
public interface ControllableTetrisModel {

  /**
   * Moves the Tetromino. 
   * 
   * @param deltaRow
   * @param deltaCol
   * @return true if the Tetromino moves, otherwise false.
   */
  boolean moveTetromino(int deltaRow, int deltaCol);

  /**
   * Rotates the Tetromino.
   * 
   * @return true if the Tetromino rotates, otherwise false.
   */
  boolean rotateTetromino();

  /**
   * Drops the Tetromino to the lowest row available.
   */
  void dropTetromino();

  /**
   * Gets the current game state.
   * 
   * @return a GameState object.
   */
  GameState getGameState();

  /**
   * Starts the game by setting the game state to ACTIVE_GAME,
   * and resets the board and all other values in case it's a replay.
   */
  void startGame();

  /**
   * Sets the game state to WELCOME_SCREEN.
   */
  void returnToWelcomeState();

  /**
   * Calculates the milliseconds between each time the Tetromino falls
   * using the current level.
   * 
   * @return the number of milliseconds between each time the Tetromino falls.
   */
  int getMilliseconds();

  /**
   * Moves the Tetromino by one step if it's in the active state
   * and if possible. If the tetromino can't move further down, 
   * it gets glued to the board, and full rows are removed, 
   * updating the score and total removed rows.
   * Then, prepares the next tetromino and the game clock.
   */
  void clockTick();

  /**
   * Removes all pieces on the board by iterating over all cells and 
   * setting the value to '-'.
   * 
   * @return an empty TetrisBoard
   */
  TetrisBoard resetTetrisBoard();

  /**
   * Pauses or plays the game depending on the state in which 'P' was pressed.
   * If the game state already was PAUSE, then it goes back to ACTIVE, and the
   * other way around.
   * 
   * @return true if game is paused, otherwise true
   */
  boolean pauseGame();

  /**
   * Returns the score.
   * 
   * @return the players score
   */
  int getScore();

  /**
   * Calculates the level based on how many rows the player has removed.
   * 
   * @return the current level of the player
   */
  int calculateLevel();
}
