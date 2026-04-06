package no.uib.inf101.sem2.platformers.model.levels;

import java.util.ArrayList;
import java.util.List;

import no.uib.inf101.sem2.grid.CellPosition;
import no.uib.inf101.sem2.grid.Grid;
import no.uib.inf101.sem2.platformers.model.entities.Coin;
import no.uib.inf101.sem2.platformers.model.entities.Enemy;
import no.uib.inf101.sem2.platformers.model.entities.LavaSpawner;
import no.uib.inf101.sem2.platformers.model.entities.Player;

public class PlatformersLevel extends Grid<Character>{
  
  private List<LavaSpawner> lavaSpawners;
  private List<Enemy> enemies;
  private Player startingPlayer;
  private Coin coin;
  
  /**
   * creates a grid to create the level on and makes empty lists for lavaspawners and enemies
   * 
   * @param rows the amount of rows in the grid
   * @param cols the amount of cols in the grid
   */
  public PlatformersLevel(int rows, int cols) {
    super(rows, cols, '-');
    this.lavaSpawners = new ArrayList<LavaSpawner>();
    this.enemies = new ArrayList<Enemy>();
  }
  
  private void setLevelLayout(String[] contents) {
    for (int i = 0; i < contents.length; i++) {
      for (int j = 0; j < contents[0].length(); j++){
        this.set(new CellPosition(i, j), contents[i].charAt(j));
      }
    }
  }
  
  /**
   * Translate an easily readable string to a maplayout
   * 
   * @param contents the string with the layout of the level
   * @param ratio the amount of times to multiply each letter of the string
   */
  protected void prettyStringToLevel(String[] contents, int ratio) {
    String[] extendedContents = new String[contents.length*ratio];
    for (int i = 0; i < contents.length; i++) {
      String line = "";
      for (int j = 0; j < contents[0].length(); j++) {
        for (int k = 0; k < ratio; k++) {
          line += contents[i].charAt(j);
        }
      }
      for (int k = 0; k < ratio; k++) {
        extendedContents[i*ratio+k] = line;
      }
    }
    setLevelLayout(extendedContents);
  }
  
  /** sets the startingplayer to a player */
  protected void setPlayer(Player startingPlayer) {
    this.startingPlayer = startingPlayer;
  }
  
  /** adds a new lavaspawner to the level */
  protected void setLavaSpawner(LavaSpawner lavaSpawner) {
    this.lavaSpawners.add(lavaSpawner);
  }
  
  /** adds a new enemy to the level */
  protected void setEnemy(Enemy enemy) {
    this.enemies.add(enemy);
  }

  /** sets the coin for the level */
  protected void setCoin(Coin coin) {
    this.coin = coin;
  }
  
  /**
   * gives the starting player
   * @return the starting player
   */
  public Player getStartingPlayer() {
    return this.startingPlayer;
  }
  
  /**
   * gives the list of lava spawners
   * @return the list of lava spawners
   */
  public List<LavaSpawner> getLavaspawners() {
    return this.lavaSpawners;
  }
  
  /**
   * gives the list of enemies
   * @return the list of enemies
   */
  public List<Enemy> getEnemies() {
    return this.enemies;
  }

  /**
   * gives the coin
   * @return the coin
   */
  public Coin getCoin() {
    return this.coin;
  }
}
