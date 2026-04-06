package no.uib.inf101.sem2.grid;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;

public class Grid<E> implements IGrid<E> {
  
  private int rows;
  private int cols;
  private List<List<E>> grid;
  
  /**
  * Creates a new grid object with a given number of rows and cols
  * 
  * @param rows the amount of rows in the grid
  * @param cols the amoint of cols in the grid
  */
  public Grid(int rows, int cols) {
    this(rows,cols,null);
  }
  
  /**
  * Creates a new grid object with a given number of rows, cols and with a defaultvalue
  * 
  * @param rows the amount of rows in the grid
  * @param cols the amoint of cols in the grid
  * @param defaultValue the default value for the cells in the grid
  */
  public Grid(int rows, int cols, E defaultValue) {
    this.rows = rows;
    this.cols = cols;
    this.grid = new ArrayList<>();
    for (int i = 0; i<rows; i++){
      this.grid.add(new ArrayList<E>());
      for (int j = 0; j<cols; j++){
        this.grid.get(i).add(defaultValue);
      }
    }
  }
  
  @Override
  public int rows() {
    return this.rows;
  }
  
  @Override
  public int cols() {
    return this.cols;
  }
  
  @Override
  public Iterator<GridCell<E>> iterator() {
    ArrayList<GridCell<E>> list = new ArrayList<GridCell<E>>();
    for (int i=0; i<this.rows; i++) {
      for (int j=0; j<this.cols; j++) {
        CellPosition pos = new CellPosition(i, j);
        list.add(new GridCell<E>(pos, get(pos)));
      }
    }
    return list.iterator();
  }
  
  @Override
  public void set(CellPosition pos, E value) {
    this.grid.get(pos.row()).set(pos.col(), value);
  }
  
  @Override
  public E get(CellPosition pos) {
    return this.grid.get(pos.row()).get(pos.col());
  }
  
  @Override
  public boolean positionIsOnGrid(CellPosition pos) {
    return (pos.row() >= 0 && pos.row() < this.rows && pos.col() >= 0 && pos.col() < this.cols);
  }
}
