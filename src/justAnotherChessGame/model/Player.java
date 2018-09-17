package justAnotherChessGame.model;

public abstract class Player {
	private boolean color;
	private GameModel game;
	public boolean getColor() {
		return this.color;
	}
	protected Player(GameModel game, boolean color) {
		this.game = game;
		this.color = color;
	}
	public abstract void notifyMove(MoveInfo m);
	public abstract void notifyTurn();	

}