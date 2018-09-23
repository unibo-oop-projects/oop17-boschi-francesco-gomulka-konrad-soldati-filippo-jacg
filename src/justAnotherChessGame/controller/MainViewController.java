package justAnotherChessGame.controller;

import java.io.File;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import justAnotherChessGame.util.FileManagement;
import justAnotherChessGame.view.ChessboardViewImpl;
import justAnotherChessGame.view.GameViewImpl;
import justAnotherChessGame.view.MainView;
import justAnotherChessGame.view.ScreenController;
import justAnotherChessGame.model.Player;
import justAnotherChessGame.model.SimpleAIPlayer;
import justAnotherChessGame.model.MinMaxAIPlayer;
import justAnotherChessGame.model.LocalPlayer;
import justAnotherChessGame.model.GameModel;

public class MainViewController {
	
	private MainView view = null;
	
	public MainViewController(Stage stage) {
		view = new MainView(this);
	}
	
	public Pane createMainMenuView() {
		return view.createContent();
	}
	
    public void createNewGame() {
        LocalPlayer white = new LocalPlayer(true);
        LocalPlayer black = new LocalPlayer(false);
        GameModel game = new GameModel(white, black);
        //setup view
        ControllerImpl ctrl = new ControllerImpl(white, black);
        //TODO: actually , the controller creates the gameView by himself.
        //not sure it's the right approach but other stuff was uglier otherwise...
    }
    
    public void createNewAIGame() {
    	LocalPlayer white = new LocalPlayer(true);
    	MinMaxAIPlayer black = new MinMaxAIPlayer(false);
    	GameModel game = new GameModel(white, black);
    	ControllerImpl ctrl = new ControllerImpl(white, null);
    }

    public void loadGame(File file) {
        LocalPlayer white = new LocalPlayer(true);
        LocalPlayer black = new LocalPlayer(false);
        GameModel game = new GameModel(white, black);
        //setup view
        ControllerImpl ctrl = new ControllerImpl(white, black);
        game.loadGame(file);
    }

}       