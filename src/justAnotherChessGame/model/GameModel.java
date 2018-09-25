package justAnotherChessGame.model;

import java.util.List;

import justAnotherChessGame.util.Point;

/**
 * Interface used to represent the state of a game and all the usefull functions.
 */
public interface GameModel {
    
    /**
     * Method which returns the color of the next expected player
     * @return: A boolean representing the next expected player
     */
    public boolean nextColor() ;
    
    /**
     * Method which requests a certain move on the chessboard
     * @param m: The move which is requested
     */
    public void requestMove(MoveInfoImpl m);
    
    /**
     * Method which returns a list of possible moves given a certain point
     * @param p: The point from which the moves will be calculated
     * @return: A list of all the possible moves from the given point
     */
    public List<MoveInfoImpl> getValidMoves(Point p);
    
    /**
     * A method which returns the currently used board
     * @return: The currently used board
     */
    public ChessboardModel getCurrentBoard();
    
    /**
     * Method which returns all the performed moves during this game
     * @return: The list of all performed moves
     */
    public List<MoveInfoImpl> getMoveHistory() ;
    
    /**
     * Method which loads a game from a list of moves
     * @param moves: The list of all moves which have ti be applied
     */
    public void loadGame(List<MoveInfoImpl> moves);
    
    /**
     * Method which returns all the performed moves during this game until a certain point
     * @param index: The index of the last move which has to be returned
     * @return: A list of all the performed moves during this game until a certain point
     */
    public List<MoveInfoImpl> getHistoryTill(int index);
    
    /**
     * Method which returns the number of all performed moves during this game
     * @return: An int representing the number of performed moves during current game
     */
    public int getMovesCount();
}
