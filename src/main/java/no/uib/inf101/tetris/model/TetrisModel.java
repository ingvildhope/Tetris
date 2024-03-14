package no.uib.inf101.tetris.model;

//import java.util.ArrayList;
//import java.util.List;

//import javax.swing.CellEditor;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.tetris.controller.ControllableTetrisModel;
import no.uib.inf101.tetris.model.tetromino.Tetromino;
import no.uib.inf101.tetris.model.tetromino.TetrominoFactory;
import no.uib.inf101.tetris.view.ViewableTetrisModel;


public class TetrisModel implements ViewableTetrisModel, ControllableTetrisModel {
    private TetrisBoard tetrisBoard;
    private TetrominoFactory tetrominoFactory;
    private Tetromino fallingTetromino;
    private GameState gameState;

    public TetrisModel(TetrisBoard TetrisBoard, TetrominoFactory TetrominoFactory) {
        this.tetrisBoard = TetrisBoard;
        this.tetrominoFactory = TetrominoFactory;
        this.fallingTetromino = tetrominoFactory.getNext().shiftedToTopCenterOf(tetrisBoard);
        this.gameState = GameState.ACTIVE_GAME;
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

        getNextTetromino();
    }

    @Override
    public void dropTetromino() {
        while (moveTetromino(1, 0)) {

        }
        glueTetromino();
    }

    @Override
    public GameState getGameState() {
        return gameState;
    }
}
