package no.uib.inf101.tetris.view;

import java.awt.Color;

/**
 * Defines the color theme for the Tetris game.
 */
public interface ColorTheme {

  /**
   * Returns the color associated with the given character symbol.
   * 
   * @param c The character representing the cell.
   * @return The color of the cell.
   */
  Color getCellColor(char c);

  /**
   * Returns the color of the frame.
   * 
   * @return The frame color.
   */
  Color getFrameColor(); 

  /**
   * Returns the background color.
   * 
   * @return The background color. 
   */
  Color getBackgroundColor();

  /**
   * Returns the color of the box when the game is over.
   * 
   * @return The color of the game over box.
   */
  Color getGameOverColor();

  /**
   * Returns the color of the border around the box.
   * 
   * @return The color of the boarder.
   */
  Color getBoarderColor();
  
} 