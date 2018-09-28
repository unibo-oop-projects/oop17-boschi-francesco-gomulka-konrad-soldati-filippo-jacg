package justanotherchessgame.controller;

import java.io.File;

import javafx.scene.layout.Pane;

/**
 * This interface is interposed between user and view, and it's able to manage all the interactions between user and view.
 */
public interface MainMenuController {

    /**
     * This function is interposed between user and view, and its used to create the main menu view. 
     * @return the graphic content of the main menu.
     */
    Pane createMainMenuView();

    /**
     * This function is used to create a game with the currently set parameters
     */
    void createGame();

    
    /**
     * Function used to resize the main menu view.
     */
    void resize();
    
    void setBlitzMode(boolean mode);
    
    void setNew(File gameFile);
    
    void setColor(boolean color);
    
    void setIA(int ia);
}
