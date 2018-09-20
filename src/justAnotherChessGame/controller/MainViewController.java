package justAnotherChessGame.controller;

import java.io.File;


import justAnotherChessGame.util.FileManagement;
import justAnotherChessGame.view.ChessboardView;
import justAnotherChessGame.view.GameView;
import justAnotherChessGame.model.Player;
import justAnotherChessGame.model.LocalPlayer;
import justAnotherChessGame.model.GameModel;

public class MainViewController {
      
    public static void createNewGame() {
    	LocalPlayer white = new LocalPlayer(true);
    	LocalPlayer black = new LocalPlayer(false);
    	GameModel game = new GameModel(white, black);
    	//setup view
    	Controller ctrl = new Controller(white, black);
    	//TODO: actually , the controller creates the gameView by himself.
    	//not sure it's the right approach but other stuff was uglier otherwise...
    }

    public static void loadGame(File file) {
        LocalPlayer white = new LocalPlayer(true);
       LocalPlayer black = new LocalPlayer(false);
       GameModel game = new GameModel(white, black);
       //setup view
       Controller ctrl = new Controller(white, black);
       game.loadGame(file);
    }

}       