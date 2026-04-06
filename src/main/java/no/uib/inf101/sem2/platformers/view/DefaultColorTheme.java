package no.uib.inf101.sem2.platformers.view;

import java.awt.Color;

public class DefaultColorTheme implements ColorTheme {

  @Override
  public Color getCellColor(char character) {
    Color color = switch (character) {
      case 'G' -> Color.GRAY;
      case 'P' -> Color.PINK;
      case 'L' -> Color.RED;
      case 'E' -> Color.CYAN;
      case 'C' -> Color.YELLOW;
      case '-' -> Color.BLACK;
      default -> throw new IllegalArgumentException("No available color for '"+character+"'");
    };
    return color;
  }

  @Override
  public Color getFrameColor() {
    return Color.PINK;
  }

  @Override
  public Color getBackgroundColor() {
    return Color.RED;
  }

  @Override
  public Color getGameOverColor() {
    return new Color(0, 0, 0, 128);
  }

  @Override
  public Color getFontColor() {
    return Color.WHITE;
  }
  
}
