package no.uib.inf101.sem2.platformers.model.levels;

import no.uib.inf101.sem2.grid.CellPosition;
import no.uib.inf101.sem2.platformers.model.entities.Coin;
import no.uib.inf101.sem2.platformers.model.entities.Player;

public class LevelOne extends PlatformersLevel {

  /** Creates the first platformers level */
  public LevelOne() {
    super(200, 400);
    setPlayer(new Player(new CellPosition(75, 10), 25, 12, 4));
    setCoin(new Coin(new CellPosition(75, 365), 25));
    prettyStringToLevel(new String[] {
      "--------",
      "--------",
      "GGGGGGGG",
      "--------"
    }, 50);
  }
  
}
