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

    public void addMove(MoveInfo m) {
        moves.add(m);
    }

    public List<MoveInfo> getMoves(){
        return moves;
    }

    public List<MoveInfo> getMovesTill(int index){
        return moves.subList(0, index);
    }
}
