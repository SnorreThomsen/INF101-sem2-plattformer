package no.uib.inf101.sem2.platformers.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ModelTest {
  @Test
  public void movePlayerTest() {

    PlatformersModel model = new PlatformersModel(null);
    
    assertTrue(model.movePlayer(0, 1));

    model = new PlatformersModel(null);

    assertFalse(model.movePlayer(1,0));
  }
}
