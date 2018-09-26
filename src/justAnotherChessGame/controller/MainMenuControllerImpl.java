package justAnotherChessGame.controller;

import java.io.File;
import javafx.scene.layout.Pane;
import justAnotherChessGame.model.MinMaxAIPlayer;
import justAnotherChessGame.util.FileManagement;
import justAnotherChessGame.view.main.MainMenuView;
import justAnotherChessGame.view.main.MainMenuViewImpl;
import justAnotherChessGame.model.LocalPlayer;
import justAnotherChessGame.model.GameModel;
import justAnotherChessGame.model.GameModelImpl;

/**
 * This class is interposed between user and main menu view, and it's able to manage all the interactions between user and view.
 */
public class MainMenuControllerImpl implements MainMenuController {

    private MainMenuView view = null;

    /**
     * Class constructor.
     */
    public MainMenuControllerImpl() {
        view = new MainMenuViewImpl(this);
    }

    public final Pane createMainMenuView() {
        return view.createContent();
    }

    public final void createNewGame() {
        LocalPlayer white = new LocalPlayer(true);
        LocalPlayer black = new LocalPlayer(false);
        new GameModelImpl(white, black);
        //setup view
        new ControllerImpl(white, black);
        //TODO: actually , the controller creates the gameView by himself.
        //not sure it's the right approach but other stuff was uglier otherwise...
    }
    
    public final void resize() {
        view.resize();
    }

    public final void createNewAIGame() {
        LocalPlayer white = new LocalPlayer(true);
        MinMaxAIPlayer black = new MinMaxAIPlayer(false);
        new GameModelImpl(white, black);
        new ControllerImpl(white, null);
    }

    public final void loadGame(final File file) {
        LocalPlayer white = new LocalPlayer(true);
        LocalPlayer black = new LocalPlayer(false);
        GameModel game = new GameModelImpl(white, black);
        //setup view
        new ControllerImpl(white, black);
        game.loadGame(FileManagement.loadFromFile(file));
    }

}       