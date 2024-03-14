package no.uib.inf101.tetris.view;

import java.awt.Color;

public interface ColorTheme {

  /**
   * @param c the represents the color to set for the cell.
   * @return the color of the cell.
   */
  Color getCellColor(char c);

  /**
   * 
   * @return the frame color.
   */
  Color getFrameColor(); 

  /**
   * 
   * @return the background color. 
   */
  Color getBackgroundColor();

  /**
   * 
   * @return the color of the screen when game over.
   */
  Color getGameOverColor();
  
} 