package no.uib.inf101.sem2.platformers.view;

import java.util.List;

import no.uib.inf101.sem2.grid.GridCell;
import no.uib.inf101.sem2.grid.GridDimension;
import no.uib.inf101.sem2.platformers.model.GameState;

public interface ViewablePlatformersModel {
  
    /**
     * Gives the GridDimension of a TetrisBoard
     * 
     * @return the amount of rows and cols
     */    
    GridDimension getDimension();

    /**
     * Gives the tiles of a TetrisBoard as an iterable
     * 
     * @return an Iterable with the tiles on the TetrisBoard
     */
    Iterable<GridCell<Character>> getTilesOnBoard();

    Iterable<GridCell<Character>> getTilesOfPlayer();

    List<Iterable<GridCell<Character>>> getTilesOfLava();

    List<Iterable<GridCell<Character>>> getTilesOfEnemies();

    Iterable<GridCell<Character>> getTilesOfCoin();

    /**
     * Gives the current gamestate
     * 
     * @return the current GameState
     */
    GameState getGameState();
}
