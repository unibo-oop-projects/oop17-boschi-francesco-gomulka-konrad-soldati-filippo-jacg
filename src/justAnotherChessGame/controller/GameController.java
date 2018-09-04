package justAnotherChessGame.controller;

import java.util.List;

import justAnotherChessGame.model.ChessGameModel;
import justAnotherChessGame.model.MoveInfo;
import justAnotherChessGame.model.Player;

public class GameController {
	private Player whitePlayer;
	private Player blackPlayer;
	private ChessGameModel gameState;
	private boolean currentTurn() {
		return gameState.nextColor();
	}
	
}
