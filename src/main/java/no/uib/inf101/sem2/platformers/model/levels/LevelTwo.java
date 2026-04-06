package no.uib.inf101.sem2.platformers.model.levels;

import no.uib.inf101.sem2.grid.CellPosition;
import no.uib.inf101.sem2.platformers.model.entities.Coin;
import no.uib.inf101.sem2.platformers.model.entities.Enemy;
import no.uib.inf101.sem2.platformers.model.entities.Player;

public class LevelTwo extends PlatformersLevel {

  /** Creates the seccond platformers level */
  public LevelTwo() {
    super(200, 400);
    setPlayer(new Player(new CellPosition(75,10), 25, 10, 4));
    setEnemy(new Enemy(new CellPosition(75, 150),25, 7, 6));
    setCoin(new Coin(new CellPosition(75, 365), 25));
    prettyStringToLevel(new String[] {
      "--------",
      "--------",
      "GGGGGGGG",
      "--------"
    }, 50);
  }
  
}
