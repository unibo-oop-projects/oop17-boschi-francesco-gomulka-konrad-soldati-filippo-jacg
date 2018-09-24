package justAnotherChessGame.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a log of all performed moves
 */
public class MovesHistory {
    private List<MoveInfo> moves;

    /**
     * Method which represents the color of the next expected move
     * @return: A boolean representing the next expected color
     */
    public boolean nextColor() {
        //After an even number of moves, white moves
        return moves.size() % 2 == 0;
    }
    
    /**
     * Constructor of the Move History
     */
    public MovesHistory() {
        moves = new ArrayList<MoveInfo>();
    }

    /**
     * Method which adds a move to the log
     * @param m: The move which has to be added to the log
     */
    public void addMove(MoveInfo m) {
        moves.add(m);
    }

    /**
     * Method which returns the list of all performed moves in the current log
     * @return: The list of all performed moves in the current log
     */
    public List<MoveInfo> getMoves(){
        return moves;
    }

    /**
     * Method which returns the list of all performed moves in the current log until a certain index
     * @return: The list of all performed moves in the current log until a certain index
     */
    public List<MoveInfo> getMovesTill(int index){
        return moves.subList(0, index);
    }
}
