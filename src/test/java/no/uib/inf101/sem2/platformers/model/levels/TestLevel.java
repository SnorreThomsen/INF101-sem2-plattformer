package no.uib.inf101.sem2.platformers.model.levels;

import no.uib.inf101.sem2.platformers.model.entities.Enemy;
import no.uib.inf101.sem2.platformers.model.entities.Player;

public class TestLevel extends PlatformersLevel {
  
  public TestLevel(int rows, int cols) {
    super(rows,cols);
  }

  public void setTestPlayer(Player player) {
    setPlayer(player);
  }

  public void setTestEnemy(Enemy enemy) {
    setEnemy(enemy);
  }
}
