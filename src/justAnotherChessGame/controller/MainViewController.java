package justAnotherChessGame.controller;

import java.util.List;

import justAnotherChessGame.model.Game;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.util.FileManagement;

public class MainViewController {
      
    public static void createNewGame() {
        Game.getIstance().newGame();
    }

    public void loadGame() {
        final List<Piece> tmp = FileManagement.loadFromFile();
        Game.getIstance().loadGame(tmp);
    }
    public void gameMode() {
        
    }
}       