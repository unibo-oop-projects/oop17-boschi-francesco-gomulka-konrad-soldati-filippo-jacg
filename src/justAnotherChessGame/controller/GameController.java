package justAnotherChessGame.controller;


import justAnotherChessGame.model.ChessGameModel;
import justAnotherChessGame.model.Player;

public class GameController {
	private Player whitePlayer;
	private Player blackPlayer;
	private ChessGameModel gameState;
	private boolean currentTurn() {
		return gameState.nextColor();
	}
	
}
