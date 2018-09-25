package justAnotherChessGame.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a log of all performed moves
 */
public class MovesHistoryImpl implements MovesHistory{
    
    private List<MoveInfo> moves;

    /**
     * Constructor of the Move History
     */
    public MovesHistoryImpl() {
        moves = new ArrayList<MoveInfo>();
    }
    
    public boolean nextColor() {
        //After an even number of moves, white moves
        return moves.size() % 2 == 0;
    }
    
    public void addMove(MoveInfo m) {
        moves.add(m);
    }

    public List<MoveInfo> getMoves() {
        return moves;
    }

    public List<MoveInfo> getMovesTill(int index) {
        return moves.subList(0, index);
    }
}
