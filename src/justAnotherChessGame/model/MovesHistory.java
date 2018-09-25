package justAnotherChessGame.model;

import java.util.List;

/**
 * Interface used to represent and manage the history of the game moves.
 */
public interface MovesHistory {
    
    /**
     * Method which represents the color of the next expected move
     * @return: A boolean representing the next expected color
     */
    public boolean nextColor();
    
    /**
     * Method which adds a move to the log
     * @param m: The move which has to be added to the log
     */
    public void addMove(MoveInfoImpl m);
    
    /**
     * Method which returns the list of all performed moves in the current log
     * @return: The list of all performed moves in the current log
     */
    public List<MoveInfoImpl> getMoves();
    
    /**
     * Method which returns the list of all performed moves in the current log until a certain index
     * @return: The list of all performed moves in the current log until a certain index
     */
    public List<MoveInfoImpl> getMovesTill(int index);
}
