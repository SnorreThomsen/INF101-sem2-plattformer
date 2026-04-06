package no.uib.inf101.sem2.platformers.model.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import no.uib.inf101.sem2.grid.CellPosition;
import no.uib.inf101.sem2.grid.GridCell;

public class PlayerTest {
  
  @Test
  public void shiftPlayerTest() {
    Player player = new Player(new CellPosition(0, 0), 2, 1, 1);

    List<GridCell<Character>> objs = new ArrayList<>();
    for (GridCell<Character> gc : player) {
      objs.add(gc);
    }

    assertEquals(4, objs.size());
    assertTrue(objs.contains(new GridCell<>(new CellPosition(0, 0), 'P')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(0, 1), 'P')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(1, 0), 'P')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(1, 1), 'P')));

    player = player.shiftedBy(1, 1);

    objs = new ArrayList<>();
    for (GridCell<Character> gc : player) {
      objs.add(gc);
    }

    assertEquals(4, objs.size());
    assertTrue(objs.contains(new GridCell<>(new CellPosition(1, 1), 'P')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(1, 2), 'P')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(2, 1), 'P')));
    assertTrue(objs.contains(new GridCell<>(new CellPosition(2, 2), 'P')));
  }
}
