package no.uib.inf101.sem2.platformers.model.levels;

import no.uib.inf101.sem2.grid.CellPosition;
import no.uib.inf101.sem2.platformers.model.entities.Coin;
import no.uib.inf101.sem2.platformers.model.entities.LavaSpawner;
import no.uib.inf101.sem2.platformers.model.entities.Player;

public class LevelFive extends PlatformersLevel {

  /** Creates the fifth platformers level */
  public LevelFive() {
    super(200,400);
    setPlayer(new Player(new CellPosition(165, 10), 15, 7, 3));
    setLavaSpawner(new LavaSpawner(new CellPosition(0, 80), 15, 9, 35));
    setLavaSpawner(new LavaSpawner(new CellPosition(0, 150), 15, 9, 35));
    setCoin(new Coin(new CellPosition(45, 370), 15));
    prettyStringToLevel(new String[] {
      "----------------------------------------",
      "----------------------------------------",
      "----------------------------------------",
      "----------------------------------------",
      "----------------------------------------",
      "----------------------------------------",
      "---------------------GGGGGGGGGGGGGGGGGGG",
      "----------------------------------------",
      "----------------------------------------",
      "------------GG--------------------------",
      "----------------------------------------",
      "---GG-----------------------------------",
      "----------------------------------------",
      "----------------------------------------",
      "GGGGGGGGGGGGGGGGGGGGGGGGGGGG------------",
      "----------------------------------------",
      "----------------------------------------",
      "----------------------------------------",
      "GGGGGGGGGGGGGGGGG----GGGGGGGGGGGGGGGGGGG",
      "----------------------------------------"
    }, 10);
  }
  
}
