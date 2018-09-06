package justAnotherChessGame.controller;

import java.io.File;
import java.util.List;

import justAnotherChessGame.model.Game;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.util.FileManagement;

public class MainViewController {
      
    public static void createNewGame() {
        Game.getIstance().newGame();
    }

    public static void loadGame(File file) {
        final List<Piece> tmp = FileManagement.loadFromFile(file);
        Game.getIstance().loadGame(tmp);
    }

}       