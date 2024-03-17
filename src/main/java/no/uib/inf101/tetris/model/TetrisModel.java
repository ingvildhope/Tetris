package no.uib.inf101.tetris.model;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.tetris.controller.ControllableTetrisModel;
import no.uib.inf101.tetris.model.tetromino.Tetromino;
import no.uib.inf101.tetris.model.tetromino.TetrominoFactory;
import no.uib.inf101.tetris.view.ViewableTetrisModel;

/**
 * Represents the main model of the Tetris game.
 */
public class TetrisModel implements ViewableTetrisModel, ControllableTetrisModel {
  private TetrisBoard tetrisBoard;
  private TetrominoFactory tetrominoFactory;
  private Tetromino fallingTetromino;
  private GameState gameState;
  private int score;
  private int milliseconds;
  private int totalRemovedRows;
  private boolean pause;

  /**
   * Constructs a TetrisModel object with the specified Tetris board and Tetromino factory.
   * Initializes the game with the welcome screen state.
   * 
   * @param TetrisBoard The Tetris board for the game.
   * @param TetrominoFactory The Tetromino factory to generate Tetrominos.
   */
  public TetrisModel(TetrisBoard TetrisBoard, TetrominoFactory TetrominoFactory) {
    this.tetrisBoard = TetrisBoard;
    this.tetrominoFactory = TetrominoFactory;
    this.fallingTetromino = tetrominoFactory.getNext().shiftedToTopCenterOf(tetrisBoard);
    this.gameState = GameState.WELCOME_SCREEN;
    this.score = 0;
    this.pause = false;
  }

  @Override
  public GridDimension getDimension() {
    return tetrisBoard;
  }

  @Override
  public Iterable<GridCell<Character>> getTilesOnBoard() {
    return tetrisBoard;
  }

  @Override
  public Iterable<GridCell<Character>> getFallingTiles() {
    return fallingTetromino;
  }

  @Override
  public boolean moveTetromino(int deltaRow, int deltaCol) {
      Tetromino candidate = fallingTetromino.shiftedBy(deltaRow, deltaCol);

      if (isLegalPosition(candidate)) {
          fallingTetromino = candidate;
          return true;
      } else {
          return false;
      }
  }

  private boolean isLegalPosition(Tetromino tetro) {
    for (GridCell<Character> cell : tetro) {
      CellPosition pos = cell.pos();

      if (!tetrisBoard.positionIsOnGrid(pos) || tetrisBoard.get(pos) != '-') {
        return false;
      }
    }
    return true;
  }

  @Override
  public boolean rotateTetromino() {
    Tetromino candidate = fallingTetromino.rotatedCopy();

    if (isLegalPosition(candidate)) {
      fallingTetromino = candidate;
      return true;
    } else {
      return false;
    }
  }

  private Tetromino getNextTetromino() {
    Tetromino nextTetromino = tetrominoFactory.getNext().shiftedToTopCenterOf(tetrisBoard);
    if (!isLegalPosition(nextTetromino)) {
      gameState = GameState.GAME_OVER;
    }
    fallingTetromino = nextTetromino;
    return nextTetromino;
  }

  private void glueTetromino() {
    for (GridCell<Character> cell: fallingTetromino) {
      CellPosition pos = cell.pos();
      tetrisBoard.set(pos, cell.value());
    }
  }

  @Override
  public void dropTetromino() {
    while (moveTetromino(1, 0)) {
    }
    glueTetromino();
    int removedRows = tetrisBoard.removeFullRows();
    updateScore(removedRows);
    totalRemovedRows += removedRows;
    getNextTetromino();
  }

  @Override
  public GameState getGameState() {
    return gameState;
  }

  private void updateScore(int removedRows) {
    int rowScore = removedRows * 100;
    score += rowScore;
  }

  @Override
  public int getMilliseconds() {
    int level = calculateLevel();
    milliseconds = Math.max(1000 - ((level - 1) * 200), 100);
    return milliseconds;
  }

  @Override
  public void clockTick() {
    if (gameState == GameState.ACTIVE_GAME) {
      boolean moved = moveTetromino(1, 0); 
      if (!moved) {
        glueTetromino(); 
        int removedRows = tetrisBoard.removeFullRows();
        updateScore(removedRows);
        totalRemovedRows += removedRows;
        getNextTetromino(); 
        getMilliseconds();
      }
    }
  }

  @Override
  public int calculateLevel() {
    return totalRemovedRows / 10 + 1;
  }

  @Override
  public void startGame() {
    tetrisBoard = resetTetrisBoard();
    totalRemovedRows = 0;
    milliseconds = getMilliseconds();
    score = 0;
    gameState = GameState.ACTIVE_GAME;
    getNextTetromino();
  }

  @Override
  public void returnToWelcomeState() {
    gameState = GameState.WELCOME_SCREEN;
  }

  @Override
  public TetrisBoard resetTetrisBoard() {
    for (int row = 0; row < tetrisBoard.rows(); row++) {
      for (int col = 0; col < tetrisBoard.cols(); col++) {
        CellPosition pos = new CellPosition(row, col);
        tetrisBoard.set(pos, '-');
      }
    }
    return tetrisBoard;
  }

  @Override
  public boolean pauseGame() {
    pause = !pause;
    if (pause) {
      gameState = GameState.PAUSE;
    }
    else {
      gameState = GameState.ACTIVE_GAME;
    }
    return pause;
  }

  @Override
  public int getScore() {
    return score;
  }
}       
