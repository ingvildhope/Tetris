package no.uib.inf101.tetris.view;

import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;

public interface ViewableTetrisModel {
    /** 
    * 
    * @return the dimension of the Tetris board.
    */
    GridDimension getDimension();

    /** 
    * 
    * @return an iterable object that iterates over all tiles in the Tetris board.
    */
    Iterable<GridCell<Character>> getTilesOnBoard();

    /**
     * 
     * @return an iterabke object that iterates over the falling tiles.
     */
    Iterable<GridCell<Character>> getFallingTiles();
}
