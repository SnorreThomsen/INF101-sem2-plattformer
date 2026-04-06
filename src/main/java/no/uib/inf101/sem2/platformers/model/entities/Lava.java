package no.uib.inf101.sem2.platformers.model.entities;

import no.uib.inf101.sem2.grid.CellPosition;

public class Lava extends Entity {

  /**
   * creates a new Lava object with a given position and size
   * 
   * @param pos the position of the upper left corner of the Lava
   * @param size the length of each side of the Lava
   */
  public Lava(CellPosition pos, int size) {
    this.pos = pos;
    this.size = size;
    this.c = 'L';
  }

  /**
   * Changes this pos to a the position speed under
   * 
   * @param speed the amount of rows the Lava falls
   */
  public void lavadropFalls(int speed) {
    this.pos = new CellPosition(this.pos.row()+speed, this.pos.col());
    // return new Lava(new CellPosition(this.pos.row()+speed, this.pos.col()), this.size);
  }
}
