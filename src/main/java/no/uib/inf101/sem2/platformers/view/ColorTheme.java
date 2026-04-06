package no.uib.inf101.sem2.platformers.view;

import java.awt.Color;

public interface ColorTheme {
    
    /**
     * returns the cell color for a given character
     * 
     * @param character that determines the color of the cell
     * @return a Color object with the correct color
     */
    Color getCellColor(char character);

    /**
     * Gives the color of the frame of the game
     * 
     * @return the frame color
     */
    Color getFrameColor();

    /**
     * Gives the color of the background of the game
     * 
     * @return the background color
     */
    Color getBackgroundColor();

    /**
     * Gives the color of the gameover screen
     * 
     * @return the gameover color
     */
    Color getGameOverColor();

    /**
     * gives the color of the font for the game
     * 
     * @return the font color
     */
    Color getFontColor();
}