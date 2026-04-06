package no.uib.inf101.sem2.platformers.model.levels;

import no.uib.inf101.sem2.grid.CellPosition;
import no.uib.inf101.sem2.platformers.model.entities.Coin;
import no.uib.inf101.sem2.platformers.model.entities.Enemy;
import no.uib.inf101.sem2.platformers.model.entities.LavaSpawner;
import no.uib.inf101.sem2.platformers.model.entities.Player;

public class LevelSix extends PlatformersLevel {
  
  /** Creates the sixth platformers level */
  public LevelSix() {
    super(200, 400);
    setPlayer(new Player(new CellPosition(175, 10), 15, 6, 3));
    setLavaSpawner(new LavaSpawner(new CellPosition(30, 200), 20, 2, 40));
    setLavaSpawner(new LavaSpawner(new CellPosition(30, 180), 20, 2, 40));
    setLavaSpawner(new LavaSpawner(new CellPosition(80, 110), 20, 2, 40));
    setLavaSpawner(new LavaSpawner(new CellPosition(20, 140), 10, 0, 999999999));
    setLavaSpawner(new LavaSpawner(new CellPosition(20, 130), 10, 0, 999999999));
    setLavaSpawner(new LavaSpawner(new CellPosition(20, 250), 10, 0, 999999999));
    setLavaSpawner(new LavaSpawner(new CellPosition(20, 260), 10, 0, 999999999));
    setEnemy(new Enemy(new CellPosition(175, 300), 15, 5, 17));
    setEnemy(new Enemy(new CellPosition(125, 10), 15, 5, 15));
    setCoin(new Coin(new CellPosition(5, 5), 15));
    prettyStringToLevel(new String[] {
      "----------------------------------------",
      "----------------------------------------",
      "GGGGGGGGGGGGG--GGGGGGGGGG--GGGGGG-------",
      "------------GGGG--------GGGG------------",
      "------------------------------------GG--",
      "----------------------------------------",
      "----------------------------GG----------",
      "----------------------------------------",
      "----------G--G--------------------------",
      "-------GGGG--GGGGG----GGGGGGGGGGGGGGGGGG",
      "----------------------------------------",
      "GG--------------------------------------",
      "----------------------------------------",
      "----------------------------------------",
      "GGGGGGGGGGGGGGGGGG----GGGGGGGGGGG-------",
      "----------------------------------------",
      "--------------------------------------GG",
      "----------------------------------------",
      "----------------------------------------",
      "GGGGGGGGGGGGGGGGGG----GGGGGGGGGGGGGGGGGG"
    }, 10);
  }
}
