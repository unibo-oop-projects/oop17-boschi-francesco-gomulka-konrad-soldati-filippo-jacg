package justAnotherChessGame.model;
import justAnotherChessGame.controller.GameController;

public abstract class Player {
	private boolean color;
	private GameController game;
	public boolean getColor() {
		return this.color;
	}
	protected Player(GameController game, boolean color) {
		this.game = game;
		this.color = color;
	}
	public abstract void notifyMove(MoveInfo m);
	public abstract void notifyTurn();	

}