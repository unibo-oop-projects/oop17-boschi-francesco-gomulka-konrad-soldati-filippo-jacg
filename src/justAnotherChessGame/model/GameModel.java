package justAnotherChessGame.model;

import justAnotherChessGame.util.Point;
import justAnotherChessGame.model.ChessboardModel;
import java.util.*;

/*
 * TODO: this should extend some interface,
 * as we need a skeleton for the different game modes.
 * The Game model represents the status of the game being played.
 * It contains the Chessboard and the moves history. It also must
 * contain reference to the players, so to notify them about the game
 * progress.
 * Core methods identified so far:
 * 		requestMove(Move m):	 receives some move request, which must be validated.
 * 								if performed successfully, must notify players
 * 		getValidMoves(Square s):	in which Locations can I actually move starting from s?
 * 									returns a list of moves
 */

public class GameModel {
	//TODO: make private and add setter/getter
	public Player whitePlayer;
	public Player blackPlayer;
	private ChessboardModel board;
	private MovesHistory history;
	public GameModel() {
		history = new MovesHistory();
		//TODO: why so many todos? Make a proper constructor for standard chessboard...
		board = ChessboardModel.getStartingBoard();
	}
	public void requestMove(MoveInfo m) {
		//Check turn validity
		//TODO: avoid possible exceptions
		if(board.getSquare(m.getFrom()).isWhite() != history.nextColor()) {
			return;
		}
		//TODO: add security checks
		if(board.move(m)) {
			//TODO: remove dbg prints
			System.out.println("check passed");
			history.addMove(m);
			//TODO: make notify a-sync
			System.out.println("notify white");
			whitePlayer.notifyMove(m);
			System.out.println("notify black");
			blackPlayer.notifyMove(m);
			//TODO: check for check/stale mate and notify it
		}else {
			//TODO: Shall we do anything when game gets a bad request?
			System.out.println("Check not passed");			
		}
	}
	public List<MoveInfo> getValidMoves(Point p){
		return MovesChecker.possibleMoves(board, p);
	}
}
