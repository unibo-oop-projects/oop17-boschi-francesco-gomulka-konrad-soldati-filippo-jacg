package justAnotherChessGame.model;

import java.io.File;
import java.util.List;
import justAnotherChessGame.util.Point;

public abstract class Player {
	protected boolean color;
	protected GameModel game;
	protected Player(boolean color) {
		this.color = color;
	}
	public void setGame(GameModel gameModel) {
		game = gameModel;
	}
	public boolean getColor() {
		return this.color;
	}
	public abstract void notifyMove(MoveInfo m);
	public abstract void requestMove(MoveInfo m);
	public abstract List<MoveInfo> possibleMoves(Point p);
	public abstract List<MoveInfo> saveGame();
}