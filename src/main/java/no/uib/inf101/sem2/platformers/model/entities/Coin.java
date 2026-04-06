package no.uib.inf101.sem2.platformers.model.entities;

import no.uib.inf101.sem2.grid.CellPosition;

public class Coin extends Entity {

  /**
   * Creates a new Coin object with a given size and position in the level
   * 
   * @param pos the position of the upper left corner of the Coin
   * @param size the length of each side
   */
  public Coin(CellPosition pos, int size) {
    this.pos = pos;
    this.size = size;
    this.c = 'C';
  }
}
