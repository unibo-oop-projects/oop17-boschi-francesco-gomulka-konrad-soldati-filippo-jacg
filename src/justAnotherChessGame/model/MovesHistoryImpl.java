package justAnotherChessGame.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a log of all performed moves
 */
public class MovesHistoryImpl implements MovesHistory{
    
    private List<MoveInfoImpl> moves;

    /**
     * Constructor of the Move History
     */
    public MovesHistoryImpl() {
        moves = new ArrayList<MoveInfoImpl>();
    }
    
    public boolean nextColor() {
        //After an even number of moves, white moves
        return moves.size() % 2 == 0;
    }
    
    public void addMove(MoveInfoImpl m) {
        moves.add(m);
    }

    public List<MoveInfoImpl> getMoves() {
        return moves;
    }

    public List<MoveInfoImpl> getMovesTill(int index) {
        return moves.subList(0, index);
    }
}
