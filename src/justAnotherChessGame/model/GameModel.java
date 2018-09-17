package justAnotherChessGame.model;

import justAnotherChessGame.util.Point;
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
	private Player whitePlayer;
	private Player blackPlayer;
	private ChessboardModel board;
	private MovesHistory history;
	public void requestMove(MoveInfo m) {
		//TODO: add security checks
		if(board.move(m)) {
			history.addMove(m);
			//TODO: make notify a-sync
			whitePlayer.notifyMove(m);
			blackPlayer.notifyMove(m);
			//TODO: check for check/stale mate and notify it
		}
	}
	public List<MoveInfo> getValidMoves(Point p){
		return MovesChecker.possibleMoves(board, p);
	}
}
