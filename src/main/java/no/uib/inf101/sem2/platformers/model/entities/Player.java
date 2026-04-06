package no.uib.inf101.sem2.platformers.model.entities;

import no.uib.inf101.sem2.grid.CellPosition;

public class Player extends Entity {
  
  private int horrisontalSpeed;
  private int verticalSpeed;

  /**
   * creates a new Player object with a given position, size and both a given horrisontal
   * and vertical speed.
   * 
   * @param pos the position of the upper left corner of the Player
   * @param size the length of each side of the Player
   * @param horrisontalSpeed the amount of cols the Player moves each time it is moved horrisontaly
   * @param verticalSpeed the amount of rows the Player moves each time it is moved verticaly
   */
  public Player(CellPosition pos, int size, int horrisontalSpeed, int verticalSpeed){
    this.pos = pos;
    this.size = size;
    this.horrisontalSpeed = horrisontalSpeed;
    this.verticalSpeed = verticalSpeed;
    this.c = 'P';
  }

  /**
   * Gives a version of this shifted by a given deltaRow and deltaCol
   * 
   * @param deltaRow the amount of rows to move
   * @param deltaCol the amount of cols to move
   * @return the shifted version of this
   */
  public Player shiftedBy(int deltaRow, int deltaCol) {
    return new Player(new CellPosition(this.pos.row()+deltaRow*this.verticalSpeed, 
    this.pos.col()+deltaCol*this.horrisontalSpeed), this.size, this.horrisontalSpeed, this.verticalSpeed);
  }
}
