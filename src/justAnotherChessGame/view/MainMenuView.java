package justAnotherChessGame.view;

import javafx.scene.layout.Pane;

/**
 * Interface used to create the main menu view.
 */
public interface MainMenuView {
    
    /**
     * Function used to create the main menu view.
     * @return the main view.
     */
    Pane createContent();
    
    /**
     * Function used to resize the main menu view when the stage is resized.
     */
    void resize();
}
