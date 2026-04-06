package no.uib.inf101.sem2.platformers.view;

import java.awt.geom.Rectangle2D;

import no.uib.inf101.sem2.grid.*;

public class CellPositionToPixelConverter {
  
  private Rectangle2D box;
  private GridDimension cd;
  private double margin;

  /**
   * creates a new CellPositionToPixelConverter object that can calculate the pixel values of a cell position in a grid
   * @param box an Rectangle2D object with the pixel areas
   * @param cd the griddimension we are calculating for
   * @param margin the margin between cells
   */
  public CellPositionToPixelConverter(Rectangle2D box, GridDimension cd, double margin){
    this.box = box;
    this.cd = cd;
    this.margin = margin;
  }

  /**
   * calculates a Rectangle2D object that has the bounds of a given cell
   * 
   * @param pos the position of the upper left corner of the cell
   * @return a Rectangle2D object with the bounds for the cell
   */
  public Rectangle2D getBoundsForCell(CellPosition pos) {
    int rows = cd.rows();
    int cols = cd.cols();

    double cellWidth = (box.getWidth() - this.margin*(cols+1))/cols;
    double cellHeight = (box.getHeight() - this.margin*(rows+1))/rows;

    double cellX = box.getX()+margin*(pos.col()+1)+cellWidth*pos.col();
    double cellY = box.getY()+margin*(pos.row()+1)+cellHeight*pos.row();


    return new Rectangle2D.Double(cellX, cellY, cellWidth, cellHeight);
  }

}