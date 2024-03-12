package no.uib.inf101.tetris.view;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridDimension;

import java.awt.geom.Rectangle2D;

/*
 * This code is from my own lab4 
 */
public class CellPositionToPixelConverter {
  private Rectangle2D box;
  private GridDimension gd;
  private double margin;

  public CellPositionToPixelConverter(Rectangle2D box, GridDimension gd, double margin) {
    this.box = box;
    this.gd = gd;
    this.margin = margin;
  }

  public Rectangle2D getBoundsForCell(CellPosition cp){
    int rows = gd.rows();
    int cols = gd.cols();

    double cellWidth = (box.getWidth() - (margin * (cols + 1))) / cols;
    double cellHeight = (box.getHeight() - (margin * (rows + 1))) / rows;

    double cellX = box.getX() + margin + (cp.col() * (cellWidth + margin));
    double cellY = box.getY() + margin + (cp.row() * (cellHeight + margin)); 

    return new Rectangle2D.Double(cellX, cellY, cellWidth, cellHeight);
  }

}
