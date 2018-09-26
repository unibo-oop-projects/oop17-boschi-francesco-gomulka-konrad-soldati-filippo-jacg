package justAnotherChessGame.view.main;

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
    
    void resize();
}
