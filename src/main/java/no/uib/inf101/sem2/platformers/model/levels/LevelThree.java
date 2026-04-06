package no.uib.inf101.sem2.platformers.model.levels;

import no.uib.inf101.sem2.grid.CellPosition;
import no.uib.inf101.sem2.platformers.model.entities.Coin;
import no.uib.inf101.sem2.platformers.model.entities.LavaSpawner;
import no.uib.inf101.sem2.platformers.model.entities.Player;

public class LevelThree extends PlatformersLevel {

  /** Creates the third platformers level */
  public LevelThree() {
    super(200,400);
    setPlayer(new Player(new CellPosition(75, 10), 25, 10, 4));
    setLavaSpawner(new LavaSpawner(new CellPosition(0, 188), 24, 7, 20));
    setCoin(new Coin(new CellPosition(75, 365), 25));
    prettyStringToLevel(new String[] {
      "--------",
      "--------",
      "GGGGGGGG",
      "--------"
    }, 50);
  }
  
}
