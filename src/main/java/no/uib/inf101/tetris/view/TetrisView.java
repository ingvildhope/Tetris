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


public class TetrisView extends JPanel {
    private ViewableTetrisModel viewableTetrisModel;
    private ColorTheme colorTheme;
    private int preferredWidth;
    private int preferredHeight;
    private int INNERMARGIN;
    

    public TetrisView(ViewableTetrisModel vTModel, int cellSize, int margin) {
        this.viewableTetrisModel = vTModel;
        this.colorTheme = new DefaultColorTheme();
        this.setBackground(colorTheme.getBackgroundColor());

        this.INNERMARGIN = margin;

        int rows = viewableTetrisModel.getDimension().rows();
        int cols = viewableTetrisModel.getDimension().cols();

        this.preferredWidth = (cellSize + margin) * cols + margin + INNERMARGIN;
        this.preferredHeight = (cellSize + margin) * rows + margin + INNERMARGIN;
    
        this.setPreferredSize(new Dimension(preferredWidth, preferredHeight));
    }
    
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        drawGame(g2);

        if (viewableTetrisModel.getGameState() == GameState.GAME_OVER) {
            g2.setColor(colorTheme.getGameOverColor());
            g2.fillRect(0, 0, preferredWidth, preferredHeight);
            
            int fontSize = preferredWidth / 8;
            Font font = new Font("Arial", Font.BOLD, fontSize);

            g2.setColor(Color.RED);
            g2.setFont(font);
            Inf101Graphics.drawCenteredString(g2, "Game\nOver", 0, 0, preferredWidth, preferredHeight);
        }
    }

    private void drawGame(Graphics2D g2) {
        Rectangle2D box = new Rectangle2D.Double(10, 10, getWidth() - 20, getHeight() - 20);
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
}
