package no.uib.inf101.sem2.platformers.model.levels;

import no.uib.inf101.sem2.grid.CellPosition;
import no.uib.inf101.sem2.platformers.model.entities.Coin;
import no.uib.inf101.sem2.platformers.model.entities.Enemy;
import no.uib.inf101.sem2.platformers.model.entities.LavaSpawner;
import no.uib.inf101.sem2.platformers.model.entities.Player;

public class LevelFour extends PlatformersLevel {
  
  /** Creates the fourth platformers level */
  public LevelFour() {
    super(200, 400);
    setPlayer(new Player(new CellPosition(125, 10), 25, 7, 6));
    setLavaSpawner(new LavaSpawner(new CellPosition(0, 225), 25, 7, 20));
    setEnemy(new Enemy(new CellPosition(125, 275), 25, 5, 20));
    setCoin(new Coin(new CellPosition(50, 10), 25));
    prettyStringToLevel(new String[] {
      "----------------",
      "----------------",
      "----------------",
      "GGGGGGGGGGG-----",
      "----------------",
      "----------------",
      "GGGGGGGGGGGGGGGG",
      "----------------"
    }, 25);
  }
}
