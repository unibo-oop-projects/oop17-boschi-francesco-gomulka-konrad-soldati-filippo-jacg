package justAnotherChessGame.controller;

import java.io.File;


import justAnotherChessGame.model.Game;

import justAnotherChessGame.util.FileManagement;


public class MainViewController {
      
    public static void createNewGame() {
        Game.getIstance().newGame();
    }

    public static void loadGame(File file) {
       FileManagement.loadFromFile(file);
    }

}       