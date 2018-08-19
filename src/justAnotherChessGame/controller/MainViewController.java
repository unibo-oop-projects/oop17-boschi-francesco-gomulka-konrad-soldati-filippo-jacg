package justAnotherChessGame.controller;

import justAnotherChessGame.model.Game;

public class MainViewController {
    
    public static void createNewGame() {
        Game game = new Game(null, 1);
        game.newGame();
    }
    public void loadGame() {
        
    }
    public void gameMode() {
        
    }
}       