package no.uib.inf101.sem2.platformers.model.entities;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import no.uib.inf101.sem2.grid.CellPosition;

public class EntitiesTest {
  @Test
  public void entitiesOverlapTest() {
    Player player = new Player(new CellPosition(2, 2), 2, 1, 1);
    Enemy enemy = new Enemy(new CellPosition(2, 2), 2, 1, 1);

    assertTrue(player.entitiesOverlap(enemy));

    player = new Player(new CellPosition(0, 0), 25, 1, 1);
    enemy = new Enemy(new CellPosition(24, 24), 25, 1, 1);

    assertTrue(player.entitiesOverlap(enemy));

    enemy = new Enemy(new CellPosition(25, 24), 25, 1, 1);

    assertFalse(player.entitiesOverlap(enemy));
  }
}
