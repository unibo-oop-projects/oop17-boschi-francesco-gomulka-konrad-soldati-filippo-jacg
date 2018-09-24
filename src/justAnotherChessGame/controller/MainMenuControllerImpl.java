package justAnotherChessGame.controller;

import java.io.File;
import java.util.List;

import javafx.scene.layout.Pane;
import justAnotherChessGame.view.MainMenuView;
import justAnotherChessGame.view.MainMenuViewImpl;
import justAnotherChessGame.model.MinMaxAIPlayer;
import justAnotherChessGame.model.MoveInfo;
import justAnotherChessGame.util.FileManagement;
import justAnotherChessGame.model.LocalPlayer;
import justAnotherChessGame.model.GameModel;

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

    public Pane createMainMenuView() {
        return view.createContent();
    }

    public void createNewGame() {
        LocalPlayer white = new LocalPlayer(true);
        LocalPlayer black = new LocalPlayer(false);
        GameModel game = new GameModel(white, black);
        //setup view
        Controller ctrl = new ControllerImpl(white, black);
        //TODO: actually , the controller creates the gameView by himself.
        //not sure it's the right approach but other stuff was uglier otherwise...
    }
    
    public void resize() {
        view.resize();
    }

    public void createNewAIGame() {
        LocalPlayer white = new LocalPlayer(true);
        MinMaxAIPlayer black = new MinMaxAIPlayer(false);
        GameModel game = new GameModel(white, black);
        Controller ctrl = new ControllerImpl(white, null);
    }

    public void loadGame(File file) {
        LocalPlayer white = new LocalPlayer(true);
        LocalPlayer black = new LocalPlayer(false);
        GameModel game = new GameModel(white, black);
        //setup view
        Controller ctrl = new ControllerImpl(white, black);
        game.loadGame(FileManagement.loadFromFile(file));
    }

}       