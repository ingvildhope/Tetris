package no.uib.inf101.tetris.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.Graphics;
import java.awt.Font;

import javax.swing.JPanel;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.tetris.model.GameState;

/**
 * Represents the view component of the Tetris game.
 */
public class TetrisView extends JPanel {
  private ViewableTetrisModel viewableTetrisModel;
  private ColorTheme colorTheme;
  
  private int preferredWidth;
  private int preferredHeight;
  private int INNERMARGIN;
  private int boardWidth;
  private int boardHeight;
  private int xBoard;
  private int yBoard;
  private int xP;
  private int yP;
  private int score;
  private int level;

  /**
   * Constructs a TetrisView object with the specified parameters.
   * 
   * @param vTModel The ViewableTetrisModel representing the model of the game.
   * @param cellSize The size of each cell.
   * @param margin The margin between cells.
   */
  public TetrisView(ViewableTetrisModel vTModel, int cellSize, int margin) {
    this.viewableTetrisModel = vTModel;
    this.colorTheme = new DefaultColorTheme();
    this.setBackground(colorTheme.getBackgroundColor());
    this.INNERMARGIN = margin;

    int rows = viewableTetrisModel.getDimension().rows();
    int cols = viewableTetrisModel.getDimension().cols();

    this.boardWidth = (cellSize + margin) * cols + margin + INNERMARGIN;
    this.boardHeight = (cellSize + margin) * rows + margin + INNERMARGIN;
    this.preferredWidth = boardWidth * 2 + 20;
    this.preferredHeight = boardHeight + (boardWidth - 20);
    this.xBoard = (preferredWidth / 2) - (boardWidth / 2);
    this.yBoard = preferredHeight - boardHeight - 20;
    this.xP = preferredWidth / 10 * 7;
    this.yP = 40;

    this.setPreferredSize(new Dimension(preferredWidth, preferredHeight));
  }
  
  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g;

    if (viewableTetrisModel.getGameState() == GameState.WELCOME_SCREEN) {
      drawWelcomeScreen(g2);
    }
    if (viewableTetrisModel.getGameState() == GameState.ACTIVE_GAME) {
      drawBoarder(g2);
      drawGame(g2);
      drawScoreAndLevel(g2);

      int fontSizeP = 15;
      Font fontP = new Font("Arial", Font.BOLD, fontSizeP);

      g2.setColor(Color.WHITE);
      g2.setFont(fontP);
      g2.drawString("Press 'P' for pause", xP, yP);
    }
    if (viewableTetrisModel.getGameState() == GameState.PAUSE) {
      drawBoarder(g2);
      drawGame(g2);
      drawScoreAndLevel(g2);
      drawPause(g2);
    }
    if (viewableTetrisModel.getGameState() == GameState.GAME_OVER) {
      drawBoarder(g2);
      drawGame(g2);
      drawGameOver(g2);
    }
  }

  private void drawBoarder(Graphics2D g2) {
    Rectangle2D frame = new Rectangle2D.Double(xBoard - 10, yBoard - 10, boardWidth + 20, boardHeight + 20);
    
    g2.setColor(colorTheme.getBoarderColor());
    g2.fill(frame);
  }

  private void drawGame(Graphics2D g2) {
    Rectangle2D box = new Rectangle2D.Double(xBoard, yBoard, boardWidth, boardHeight);

    g2.setColor(colorTheme.getFrameColor());
    g2.fill(box);
    
    CellPositionToPixelConverter cp = new CellPositionToPixelConverter(box, viewableTetrisModel.getDimension(), INNERMARGIN);

    drawCells(g2, viewableTetrisModel.getTilesOnBoard(), cp, colorTheme);
    drawCells(g2, viewableTetrisModel.getFallingTiles(), cp, colorTheme);
  }   

  private static void drawCells(Graphics2D g2, Iterable<GridCell<Character>> cells, 
    CellPositionToPixelConverter cpConverter, ColorTheme ColorTheme) {
    
    for (GridCell<Character> cell : cells) {
      CellPosition pos = cell.pos();
      Rectangle2D cellBox = cpConverter.getBoundsForCell(pos);
      Color color = ColorTheme.getCellColor(cell.value());

      g2.setColor(color);
      g2.fill(cellBox);
    }
  }

  /**
   * Updates the score and level of the Tetris game.
   * 
   * @param score The new score of the game.
   * @param level The new level of the game.
   */
  public void updateScoreAndLevel(int score, int level) {
    this.score = score;
    this.level = level;
    repaint();
  }

  private void drawWelcomeScreen(Graphics2D g2) {
    int fontSize1 = preferredWidth / 12;
    int fontsize2 = preferredWidth / 18;
    Font font1 = new Font("Arial", Font.BOLD, fontSize1);
    Font font2 = new Font("Arial", Font.BOLD, fontsize2);

    g2.setColor(Color.WHITE);
    g2.setFont(font1);
    Inf101Graphics.drawCenteredString(g2, "Welcome to Tetris!", 0, 0, preferredWidth, preferredHeight);

    g2.setColor(Color.WHITE);
    g2.setFont(font2);
    Inf101Graphics.drawCenteredString(g2, "Press 'ENTER' to play", 0, 40, preferredWidth, preferredHeight);
  }

  private void drawGameOver(Graphics2D g2) {
    g2.setColor(colorTheme.getGameOverColor());
    g2.fillRect(xBoard, yBoard, boardWidth, boardHeight);
    
    int fontSize1 = boardWidth / 8;
    int fontSize2 = boardWidth / 15;
    int fontSizeScore = boardWidth / 7;
    int fontSizeLevel = boardWidth / 9;

    Font font1 = new Font("Arial", Font.BOLD, fontSize1);
    Font font2 = new Font("Arial", Font.BOLD, fontSize2);
    Font fontScore = new Font("Arial", Font.BOLD, fontSizeScore);
    Font fontLevel = new Font("Arial", Font.BOLD, fontSizeLevel);

    g2.setColor(Color.RED);
    g2.setFont(font1);
    Inf101Graphics.drawCenteredString(g2, "GAME OVER", xBoard, yBoard - 40, boardWidth, boardHeight);

    g2.setColor(Color.YELLOW);
    g2.setFont(font2);
    Inf101Graphics.drawCenteredString(g2, "Press 'ENTER' to return to home", xBoard, yBoard + 170, boardWidth, boardHeight);

    g2.setColor(Color.WHITE);
    g2.setFont(fontScore);
    Inf101Graphics.drawCenteredString(g2, "SCORE: " + Integer.toString(score), xBoard, yBoard + 15, boardWidth, boardHeight);

    g2.setColor(Color.WHITE);
    g2.setFont(fontLevel);
    Inf101Graphics.drawCenteredString(g2, "LEVEL: " + Integer.toString(level), xBoard, yBoard + 50, boardWidth, boardHeight);
  }

  private void drawPause(Graphics2D g2) {
    g2.setColor(colorTheme.getGameOverColor());
    g2.fillRect(xBoard, yBoard, boardWidth, boardHeight);
    int fontSize = boardWidth / 8;
    int fontSizeP = 15;
    Font font = new Font("Arial", Font.BOLD, fontSize);
    Font fontP = new Font("Arial", Font.BOLD, fontSizeP);

    g2.setColor(Color.WHITE);
    g2.setFont(font);
    Inf101Graphics.drawCenteredString(g2, "PAUSE", xBoard, yBoard, boardWidth, boardHeight);

    g2.setColor(Color.WHITE);
    g2.setFont(fontP);
    g2.drawString("Press 'P' for pause", xP, yP);
  }

  private void drawScoreAndLevel(Graphics2D g2) {
    g2.setColor(Color.WHITE);
    g2.setFont(new Font("Arial", Font.BOLD, 20));
    Inf101Graphics.drawCenteredString(g2, "Score: " + Integer.toString(score), 0, 0, preferredWidth, preferredHeight / 100 * 15);

    g2.setColor(Color.WHITE);
    g2.setFont(new Font("Arial", Font.BOLD, 40));
    Inf101Graphics.drawCenteredString(g2, "Level: " + Integer.toString(level), 0, 0, preferredWidth, preferredHeight / 100 * 40);
  }
}
