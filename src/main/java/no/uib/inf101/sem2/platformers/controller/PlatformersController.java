package no.uib.inf101.sem2.platformers.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.ActionEvent;

import javax.swing.Timer;

import no.uib.inf101.sem2.platformers.eventBus.EventBus;
import no.uib.inf101.sem2.platformers.eventBus.RepaintEvent;
import no.uib.inf101.sem2.platformers.model.GameState;
import no.uib.inf101.sem2.platformers.view.PlatformersView;

public class PlatformersController implements KeyListener {
  
  private ControllablePlatformersModel model;
  private Timer timer;
  private EventBus eventBus;
  
  public PlatformersController(ControllablePlatformersModel model, PlatformersView view, EventBus eventBus) {
    this.model = model;
    this.eventBus = eventBus;
    this.timer = new Timer(this.model.getTimeInterval(), this::clockTick);
    setTimerSettings(this.timer);
    
    
    
    view.setFocusable(true);
    view.addKeyListener(this);
    this.timer.start();
  }
  
  private void setTimerSettings(Timer timer) {
    timer.setDelay(this.model.getTimeInterval());
    timer.setInitialDelay(this.model.getTimeInterval());
  }
  
  @Override
  public void keyTyped(KeyEvent e) {
    // TODO Auto-generated method stub
  }
  
  @Override
  public void keyPressed(KeyEvent e) {
    if (!(this.model.getGameState() == GameState.FINISHED)) {
      if (e.getKeyCode() == KeyEvent.VK_LEFT) {
        this.model.movePlayer(0, -1);
      }
      else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
        this.model.movePlayer(0, 1);
      }
      else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
        this.model.jumpPlayer();
      }
      this.eventBus.post(new RepaintEvent());
    }
  }
  
  private void clockTick(ActionEvent event) {
    if (this.model.getGameState()!=GameState.FINISHED) {
      this.model.clockTick();
      setTimerSettings(this.timer);
      this.eventBus.post(new RepaintEvent());
    }
  }
  
  @Override
  public void keyReleased(KeyEvent e) {
    // TODO Auto-generated method stub
  }
  
}
