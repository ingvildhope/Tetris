package no.uib.inf101.tetris.view;

import java.awt.Color;

public class DefaultColorTheme implements ColorTheme{

  @Override
  public Color getCellColor(char c) {
    Color color = switch(c) {
      case 'r' -> Color.RED;
      case 'g' -> Color.GREEN;
      case 'y' -> Color.YELLOW;
      case 'b' -> Color.BLUE;
      case '-' -> Color.BLACK;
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
    Color color = Color.BLACK;
    return color;
  }

  @Override
  public Color getBackgroundColor() {
    Color color = Color.MAGENTA;
    return color;
  }

  @Override
  public Color getGameOverColor() {
    Color color = new Color(0, 0, 0, 180);
    return color;
  }
  
}
