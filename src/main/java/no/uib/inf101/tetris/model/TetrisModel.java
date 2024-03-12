package no.uib.inf101.tetris.model;

//import java.util.ArrayList;

//import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;
import no.uib.inf101.tetris.model.tetromino.Tetromino;
import no.uib.inf101.tetris.model.tetromino.TetrominoFactory;
//import no.uib.inf101.tetris.model.TetrisBoard;
import no.uib.inf101.tetris.view.ViewableTetrisModel;
//import no.uib.inf101.tetris.view.TetrisView;

public class TetrisModel implements ViewableTetrisModel {
    private TetrisBoard tetrisBoard;
    private TetrominoFactory tetrominoFactory;
    private Tetromino fallingTetromino;

    public TetrisModel(TetrisBoard TetrisBoard, TetrominoFactory TetrominoFactory) {
        this.tetrisBoard = TetrisBoard;
        this.tetrominoFactory = TetrominoFactory;
        this.fallingTetromino = tetrominoFactory.getNext().shiftedToTopCenterOf(tetrisBoard);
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

}
