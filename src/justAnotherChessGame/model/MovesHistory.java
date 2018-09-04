package justAnotherChessGame.model;

import java.util.ArrayList;
import java.util.List;

public class MovesHistory {
	private List<MoveInfo> moves;
	public boolean nextColor() {
		//After an even number of moves, white moves
		return moves.size() % 2 == 0;
	}
	public MovesHistory() {
		moves = new ArrayList<MoveInfo>();
	}
}
