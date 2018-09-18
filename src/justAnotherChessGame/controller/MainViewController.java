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
    	//TODO: Game is deprecated, shouldn't be used at all
        //Game.getIstance().newGame();
    	GameModel game = new GameModel();
    	Player white = new LocalPlayer(game, true, true);
    	Player black = new LocalPlayer(game, false, false);
    	//TODO: is it possible to use constructors instead of setter?
    	game.whitePlayer = white;
    	game.blackPlayer = black;
    	//setup view
    	//TODO: check everything is created correctly
    	ChessboardView cv = BoardController.cb = new ChessboardView(true);
    	//TODO: read above
    	BoardController.defineStartPositions();
    	GameView.creategameView(cv);
    	BoardController.whitePlayer = white;
    	BoardController.blackPlayer = black;
    }

    public static void loadGame(File file) {
       FileManagement.loadFromFile(file);
    }

}       