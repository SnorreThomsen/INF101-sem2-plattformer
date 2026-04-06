package no.uib.inf101.sem2.platformers.model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.Timer;

import java.awt.event.ActionEvent;

import no.uib.inf101.sem2.grid.GridCell;
import no.uib.inf101.sem2.grid.GridDimension;
import no.uib.inf101.sem2.platformers.controller.ControllablePlatformersModel;
import no.uib.inf101.sem2.platformers.eventBus.EventBus;
import no.uib.inf101.sem2.platformers.eventBus.RepaintEvent;
import no.uib.inf101.sem2.platformers.model.entities.Coin;
import no.uib.inf101.sem2.platformers.model.entities.Enemy;
import no.uib.inf101.sem2.platformers.model.entities.Lava;
import no.uib.inf101.sem2.platformers.model.entities.LavaSpawner;
import no.uib.inf101.sem2.platformers.model.entities.Player;
import no.uib.inf101.sem2.platformers.model.levels.LevelFive;
import no.uib.inf101.sem2.platformers.model.levels.LevelFour;
import no.uib.inf101.sem2.platformers.model.levels.LevelOne;
import no.uib.inf101.sem2.platformers.model.levels.LevelSix;
import no.uib.inf101.sem2.platformers.model.levels.LevelThree;
import no.uib.inf101.sem2.platformers.model.levels.LevelTwo;
import no.uib.inf101.sem2.platformers.model.levels.PlatformersLevel;
import no.uib.inf101.sem2.platformers.view.ViewablePlatformersModel;

public class PlatformersModel implements ViewablePlatformersModel, ControllablePlatformersModel{

  private PlatformersLevel level;
  private GameState state;
  private Player player;
  private List<LavaSpawner> lavaSpawners;
  private List<Enemy> enemies;
  private Coin coin;
  private boolean playerJumping;
  private Timer jumpTimer;
  private Timer fallTimer;
  private int jumpCount;
  private EventBus eventBus;

  /**
   * Creates a new model object, starts of the first level and saves the eventbus
   * @param eventBus the eventbus to call for a repaint in the view
   */
  public PlatformersModel(EventBus eventBus) {
    this.level = new LevelOne();
    this.player = level.getStartingPlayer();
    this.lavaSpawners = level.getLavaspawners();
    this.enemies = level.getEnemies();
    this.coin = level.getCoin();
    this.state = GameState.LEVEL_ONE;
    this.playerJumping = false;
    this.eventBus = eventBus;
  }

  /**
   * gives the GridDimension of the level
   * @return GridDimension of the level
   */
  public GridDimension getDimension() {
    return this.level;
  }

  @Override
  public Iterable<GridCell<Character>> getTilesOnBoard() {
    return this.level;
  }

  @Override
  public Iterable<GridCell<Character>> getTilesOfPlayer() {
    return this.player;
  }

  @Override
  public List<Iterable<GridCell<Character>>> getTilesOfLava() {
    ArrayList<Iterable<GridCell<Character>>> list = new ArrayList<>();
    for (LavaSpawner lavaSpawner : lavaSpawners) {
      list.add(lavaSpawner);
    }
    return list;
  }

  @Override
  public List<Iterable<GridCell<Character>>> getTilesOfEnemies() {
    ArrayList<Iterable<GridCell<Character>>> list = new ArrayList<>();
    for (Enemy enemy : this.enemies) {
      list.add(enemy);
    }
    return list;
  }

  @Override
  public Iterable<GridCell<Character>> getTilesOfCoin() {
    return this.coin;
  }

  @Override
  public GameState getGameState() {
    return this.state;
  }

  @Override
  public int getTimeInterval() {
    return 100;
  }

  @Override
  public boolean movePlayer(int deltaRow, int deltaCol) {
    Player candidate = player.shiftedBy(deltaRow, deltaCol);
    if (isLegalPosition(candidate)) {
      this.player = candidate;
      if (playerHitsLavaOrEnemy()) playerDies();
      if (this.player.entitiesOverlap(this.coin)) levelWon();
      return true;
    }
    return false;
  }

  @Override
  public void jumpPlayer() {
    if (playerOnGround()) {
      this.playerJumping = true;
      this.jumpCount = 0;
      this.jumpTimer = new Timer(getJumpInterval(), this::jumpIncrement);
      this.jumpTimer.setDelay(getJumpInterval());
      this.jumpTimer.setInitialDelay(0);
      this.jumpTimer.start();
    }
  }

  @Override
  public void clockTick() {
    for (LavaSpawner lavaSpawner : lavaSpawners) {
      lavaSpawner.lavaFalls();
    }
    for (Enemy enemy : enemies) {
      enemy.moveEnemy();
    }
    if (playerHitsLavaOrEnemy()) playerDies();
    if (!playerOnGround() && !this.playerJumping) {
      if (this.fallTimer == null || !this.fallTimer.isRunning()) {
        playerFalls();
      }
    }
  }

  private boolean isLegalPosition(Player candidate) {
    for (GridCell<Character> gcp : candidate) {
      if (!this.level.positionIsOnGrid(gcp.pos())) return false;
      if (this.level.get(gcp.pos()) != '-') return false;
    }
    return true;
  }

  private boolean playerHitsLavaOrEnemy() {
    for (LavaSpawner lavaSpawner : this.lavaSpawners) {
      if (this.player.entitiesOverlap(lavaSpawner)) {
        return true;
      }
      for (Lava lavadrop : lavaSpawner.getLavadrops()) {
        if (this.player.entitiesOverlap(lavadrop)) {
          return true;
        }
      }
    }
    for (Enemy enemy : this.enemies) {
      if (this.player.entitiesOverlap(enemy)) return true;
    }
    return false;
  }


  private void playerDies() {
    this.player = this.level.getStartingPlayer();
  }

  private void playerFalls() {
    this.fallTimer = new Timer(getFallInterval(), this::fallIncrement);
    this.fallTimer.setDelay(getFallInterval());
    this.fallTimer.setInitialDelay(0);
    this.fallTimer.start();
  }

  private void fallIncrement(ActionEvent event) {
    if (!playerOnGround()) {
      movePlayer(1,0);
      this.eventBus.post(new RepaintEvent());
    }
    else {
      this.fallTimer.stop();
    }
  }

  private int getFallInterval() {
    return 150;
  }

  private void jumpIncrement(ActionEvent event) {
    if (this.jumpCount < 15) {
      movePlayer(-1, 0);
      this.eventBus.post(new RepaintEvent());
      this.jumpCount++;
    }
    else {
      this.playerJumping = false;
      this.jumpTimer.stop();
    }
  }

  private int getJumpInterval() {
    return 80;
  }

  private boolean playerOnGround() {
    Player candidate = player.shiftedBy(1,0);
    if (playerFallsOffLevel()) playerDies();
    if (isLegalPosition(candidate)) {
      return false;
    }
    return true;
  }

  private void levelWon() {
    getNextLevel();
    this.player = level.getStartingPlayer();
    this.lavaSpawners = level.getLavaspawners();
    this.enemies = level.getEnemies();
    this.coin = level.getCoin();
  }

  private boolean playerFallsOffLevel() {
    Player candidate = this.player.shiftedBy(1, 0);
    for (GridCell<Character> cell : candidate) {
      if (!this.level.positionIsOnGrid(cell.pos())) {
        return true;
      }
    }
    return false;
  }

  private void getNextLevel() {
    switch (this.state) {
      case LEVEL_ONE: {
        this.level = new LevelTwo();
        this.state = GameState.LEVEL_TWO;
        break;
      }
      case LEVEL_TWO: {
        this.level = new LevelThree();
        this.state = GameState.LEVEL_THREE;
        break;
      }
      case LEVEL_THREE: {
        this.level = new LevelFour();
        this.state = GameState.LEVEL_FOUR;
        break;
      }
      case LEVEL_FOUR: {
        this.level = new LevelFive();
        this.state = GameState.LEVEL_FIVE;
        break;
      }
      case LEVEL_FIVE: {
        this.level = new LevelSix();
        this.state = GameState.LEVEL_SIX;
        break;
      }
      case LEVEL_SIX: {
        this.state = GameState.FINISHED;
        break;
      }
      case WELCOME_SCREEN:
        break;
      default:
        throw new IllegalArgumentException("Next level could not be found");
    }
  }
}
