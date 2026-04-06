package no.uib.inf101.sem2.platformers.model.entities;

import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.swing.Timer;

import no.uib.inf101.sem2.grid.CellPosition;
import no.uib.inf101.sem2.grid.GridCell;

public class LavaSpawner extends Entity {

  private int speed;
  private List<Lava> lavadrops;
  private Timer spawnTimer;

  /**
   * Creates a new LavaSpawner object that has a given position and size, with the speed 
   * of the lavadrops it spawns and how frequently they are to spawn. Starts a timer that
   * creates new lavadrops each interval.
   * 
   * @param pos
   * @param size
   * @param speed
   * @param spawnInterval
   */
  public LavaSpawner(CellPosition pos, int size, int speed, int spawnInterval) {
    this.pos = pos;
    this.size = size;
    this.speed = speed;
    spawnInterval = spawnInterval*100;
    this.c = 'L';

    this.lavadrops = new ArrayList<Lava>();
    this.lavadrops.add(new Lava(pos, size));

    this.spawnTimer = new Timer(spawnInterval, this::spawnLava);
    this.spawnTimer.setDelay(spawnInterval);
    this.spawnTimer.setInitialDelay(spawnInterval);
    this.spawnTimer.start();
  }

  /**
   * Calls on function in Lava to drop all the lavadrops by the speed
   */
  public void lavaFalls() {
    for (Lava lava : lavadrops) {
      lava.lavadropFalls(this.speed);
    }
  }

  private void spawnLava(ActionEvent event) {
    lavadrops.add(new Lava(this.pos, this.size));
  }

  /**
   * gives the list of lavadrops
   * 
   * @return the list of lavadrops
   */
  public List<Lava> getLavadrops() {
    return lavadrops;
  }

  @Override
  public Iterator<GridCell<Character>> iterator() {
    ArrayList<GridCell<Character>> list = new ArrayList<GridCell<Character>>();
    for (int i=0; i<size; i++) {
      for (int j=0; j<size; j++) {
        CellPosition pos = new CellPosition(this.pos.row()+i, this.pos.col()+j);
        list.add(new GridCell<Character>(pos, 'L'));
      }
    }
    for (Lava lava : lavadrops) {
      for (GridCell<Character> cell : lava) {
        list.add(cell);
      }
    }
    return list.iterator();
  }
}
