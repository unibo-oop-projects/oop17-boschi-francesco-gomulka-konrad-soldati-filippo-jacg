package justAnotherChessGame.model;

public class ChessGameModel {
	private ChessboardModel board;
	private MovesHistory history;
	
	public boolean nextColor() {
		return history.nextColor();
	}
	
}
