package no.uib.inf101.sem2.platformers.model.entities;

import java.util.ArrayList;
import java.util.Iterator;

import no.uib.inf101.sem2.grid.CellPosition;
import no.uib.inf101.sem2.grid.GridCell;

public class Entity implements Iterable<GridCell<Character>> {
  
  protected CellPosition pos;
  protected int size;
  protected char c;

  /**
   * Checks if two different Entities overlap by going over the indexes of the other entity and 
   * checking if they are in this
   * 
   * @param other the Entity we want to check if overlaps with this
   * @return true if they overlap, else false
   */
  public boolean entitiesOverlap(Entity other) {
    for (int i = 0; i < other.size; i++) {
      for (int j = 0; j < other.size; j++) {
        if (positionInEntity(new CellPosition(other.pos.row()+i, other.pos.col()+j))) {
          return true;
        }
      }
    }
    return false;
  }

  private boolean positionInEntity(CellPosition pos) {
    for (int i = 0; i < this.size; i++) {
      for (int j = 0; j < this.size; j++) {
        if (pos.equals(new CellPosition(this.pos.row()+i, this.pos.col()+j))) {
          return true;
        }
      }
    }
    return false;
  }

  @Override
  public Iterator<GridCell<Character>> iterator() {
    ArrayList<GridCell<Character>> list = new ArrayList<GridCell<Character>>();
    for (int i=0; i<size; i++) {
      for (int j=0; j<size; j++) {
        CellPosition pos = new CellPosition(this.pos.row()+i, this.pos.col()+j);
        list.add(new GridCell<Character>(pos, this.c));
      }
    }
    return list.iterator();
  }
}
