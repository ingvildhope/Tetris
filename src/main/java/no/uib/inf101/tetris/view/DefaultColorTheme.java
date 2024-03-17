package no.uib.inf101.tetris.view;

import java.awt.Color;

/**
 * Represents the default color theme for the Tetris game.
 */
public class DefaultColorTheme implements ColorTheme{

  @Override
  public Color getCellColor(char c) {
    Color color = switch(c) {
      case '-' -> Color.BLACK;
      case ' ' -> Color.WHITE;
      case 'L' -> Color.decode("#FF8C00");
      case 'J' -> Color.BLUE;
      case 'S' -> Color.GREEN;
      case 'Z' -> Color.RED;
      case 'T' -> Color.MAGENTA;
      case 'I' -> Color.CYAN;
      case 'O' -> Color.YELLOW;
      default -> throw new IllegalArgumentException("No available  color for '" + c + "'");
    };
    return color;
  }

  @Override
  public Color getFrameColor() {
    Color color = Color.decode("#3B3C36");
    return color;
  }

  @Override
  public Color getBackgroundColor() {
    Color color = Color.decode("#00009C");
    return color;
  }

  @Override
  public Color getGameOverColor() {
    Color color = new Color(0, 0, 0, 180);
    return color;
  }

  @Override
  public Color getBoarderColor() {
    Color color = Color.LIGHT_GRAY;
    return color;
  }
}