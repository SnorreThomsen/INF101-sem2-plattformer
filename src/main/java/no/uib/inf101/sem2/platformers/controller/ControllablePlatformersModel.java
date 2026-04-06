package no.uib.inf101.sem2.platformers.controller;

import no.uib.inf101.sem2.platformers.model.GameState;

public interface ControllablePlatformersModel {
  
  /**
  * Calls on the Player object and creates a new one shifted in a direction, 
  * then checks if the position is legal and then if it overlaps with other 
  * entities that can affect the player
  * 
  * @param deltaRow the number of rows the Player is to be moved
  * @param deltaCol the number of cols the Player is to be moved
  * @return wether the move was sucessful or not
  */
  boolean movePlayer(int deltaRow, int deltaCol);
  
  /**
  * Gives out the current GameState.
  * 
  * @return the GameState
  */
  GameState getGameState();
  
  /**
  * Gives out the time interval for the clockTick timer in the controller
  *
  * @return the time interval
  */
  int getTimeInterval();
  
  /** Checks if the Player is in the air and drops them if they are, moves all the enemy entities in the model,
   * and checks if the player dies in the position
   * 
  */
  void clockTick();
  
  /**
   * Starts a timer that moves the player upwards in a jumping motion
   */
  void jumpPlayer();
}
