package no.uib.inf101.sem2.platformers.model.entities;

import no.uib.inf101.sem2.grid.CellPosition;

public class Enemy extends Entity {

  private int speed;
  private int spread;
  private int counter;
  private boolean movingLeft;
  
  /**
   * Creates a new Enemy object with a given position on the level, and with a given size, speed and spread
   * 
   * @param pos the position of the upper left corner of the Enemy
   * @param size the length of each side
   * @param speed the amount of cols/rows the enemy moves each time it is moved
   * @param spread the amount of times the enemy moves in a direction before turning around
   */
  public Enemy(CellPosition pos, int size, int speed, int spread) {
    this.pos = pos;
    this.size = size;
    this.speed = speed;
    this.spread = spread;
    this.c = 'E';
  }

  /**
   * Moves the Enemy in a direction until the spread is reach, then it turns and moves backwards in the opposite direcion.
   * Changes this pos when moving
   */
  public void moveEnemy() {
    if (this.movingLeft) {
      this.pos = new CellPosition(this.pos.row(), this.pos.col()-speed);
    }
    if (!this.movingLeft) {
      this.pos = new CellPosition(this.pos.row(), this.pos.col()+speed);
    }
    this.counter++;
    if (this.counter%this.spread==0) this.movingLeft = !this.movingLeft;
  }

}
