package no.uib.inf101.sem2.platformers.view;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Graphics;
import javax.swing.JPanel;
import java.awt.Shape;
import java.awt.geom.Rectangle2D;

import no.uib.inf101.sem2.grid.*;
import no.uib.inf101.sem2.platformers.eventBus.EventBus;
import no.uib.inf101.sem2.platformers.eventBus.RepaintEvent;
import no.uib.inf101.sem2.platformers.model.GameState;

public class PlatformersView extends JPanel {

  private ViewablePlatformersModel model;
  private ColorTheme theme;

  private static final double MARGIN = 0;

  /**
   * creates a new PlatformersView that can draw up our levels. Takes a model that has the information about the levels
   * and an eventbus to handle repaint requests
   * @param model
   * @param eventBus
   */
  public PlatformersView(ViewablePlatformersModel model, EventBus eventBus) {
        this.model = model;
        eventBus.register(this::repaintView);

        this.theme = new DefaultColorTheme();

        this.setBackground(theme.getBackgroundColor());
        this.setFocusable(true);
        this.setPreferredSize(new Dimension(1600, 800));
    }
  
  private void repaintView(RepaintEvent event){
    this.repaint();
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g;
    drawGame(g2);
  }

  private void drawGame(Graphics2D g2) {

    double x = MARGIN;
    double y = MARGIN;
    double width = this.getWidth()-2*MARGIN;
    double height = this.getHeight()-2*MARGIN;

    Rectangle2D box = new Rectangle2D.Double(x,y,width,height);

    Shape shape = box;

    g2.setColor(theme.getFrameColor());
    g2.fill(shape);
    g2.draw(shape);

    CellPositionToPixelConverter converter = new CellPositionToPixelConverter(
      box, this.model.getDimension(), MARGIN);

    // Tegner brettet
    drawCells(g2, this.model.getTilesOnBoard(), converter, this.theme);
    // Tegner tetrominoen
    drawCells(g2, this.model.getTilesOfPlayer(), converter, this.theme);
    //tegner lavaen
    for (Iterable<GridCell<Character>> lavaSpawner : this.model.getTilesOfLava()) {
      drawCells(g2, lavaSpawner, converter, this.theme);
    }
    //tegner fiendene
    for (Iterable<GridCell<Character>> enemy : this.model.getTilesOfEnemies()) {
      drawCells(g2, enemy, converter, this.theme);
    }
    //tegner myntene
    drawCells(g2, this.model.getTilesOfCoin(), converter, this.theme);

    //skriver teksten for introduksjonen
    if (model.getGameState() == GameState.LEVEL_ONE) {
      g2.setColor(theme.getFontColor());
      g2.setFont(new Font("Arial", Font.BOLD, 25));
      Inf101Graphics.drawCenteredString(g2, 
      "Welcome to SuperSnozzi! Use the left and right"+'\n'+"arrowkeys to move your player", x, y, width, height);
      g2.draw(shape);
    }
    //skriver teksten for level 2
    if (model.getGameState() == GameState.LEVEL_TWO) {
      g2.setColor(theme.getFontColor());
      g2.setFont(new Font("Arial", Font.BOLD, 25));
      Inf101Graphics.drawCenteredString(g2, 
      "This is an enemy, you can press space to jump over them!", x, y, width, height);
      g2.draw(shape);
    }

    if (model.getGameState() == GameState.LEVEL_THREE) {
      g2.setColor(theme.getFontColor());
      g2.setFont(new Font("Arial", Font.BOLD, 25));
      Inf101Graphics.drawCenteredString(g2, 
      "And thats lava, might be best to avoid it!", x, y, width, height);
      g2.draw(shape);
    }

    if (model.getGameState() == GameState.FINISHED) {
      box = new Rectangle2D.Double(0,0,width,height);
      shape = box;
      g2.setColor(theme.getGameOverColor());
      g2.fill(shape);
      g2.setColor(theme.getFontColor());
      g2.setFont(new Font("Arial", Font.BOLD, 50));
      Inf101Graphics.drawCenteredString(g2, "Finished!", x, y, width, height);
      g2.draw(shape);
    }
  }

  private static void drawCells(Graphics2D g2, Iterable<GridCell<Character>> model, 
  CellPositionToPixelConverter converter, ColorTheme theme) {
    for (GridCell<Character> cell : model) {
      Rectangle2D box = converter.getBoundsForCell(cell.pos());
      Shape shape = box;
      g2.setColor(theme.getCellColor(cell.value()));
      g2.fill(shape);
      g2.draw(shape);
    }
  }
}
