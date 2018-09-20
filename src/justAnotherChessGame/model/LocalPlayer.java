package justAnotherChessGame.model;

import java.io.File;
import java.util.List;

import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.util.Point;

public class LocalPlayer extends Player {
	/*
	 * TODO: as boardcontroller should become a non-static entity,
	 * this should be rewritten and be a nullable reference (optional)
	 * to the board controller himself
	 */
	private boolean controlBoard;
	public LocalPlayer(GameModel game, boolean color, boolean controlBoard) {
		super(game, color);
		this.controlBoard = controlBoard;
		if(color) {
			BoardController.whitePlayer = this;
		} else {
			BoardController.blackPlayer = this;
		}
	}

	@Override
	public void notifyMove(MoveInfo m) {
		//TODO: make async
		if(controlBoard) {
			//TODO: remove dbg print
			System.out.println("notifying move to bc");
			BoardController.notifyMove(m);
		}
	}

	@Override
	public void requestMove(MoveInfo m) {
		//TODO: make async
		game.requestMove(m);
	}

	@Override
	public List<MoveInfo> possibleMoves(Point p) {
		return game.getValidMoves(p);
	}
	
	public void saveGame(File file) {
		this.game.saveGame(file);
	}

}
