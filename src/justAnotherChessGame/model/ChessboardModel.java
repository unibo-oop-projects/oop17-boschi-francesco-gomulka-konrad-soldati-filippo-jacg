package justAnotherChessGame.model;

import java.util.List;

import justAnotherChessGame.util.Point;

/**
 * Interface used to manage and create a chessboard.
 */
public interface ChessboardModel {
    /**
     * Method which returns the chessboard matrix
     * @return: The chessboard
     */
    public Piece[][] getBoard();
    
    /**
     * Method which returns the king piece of a given color
     * @param color: The color of the requested king
     * @return: The King Piece of a given color
     */
    public King getKing(boolean color);
    
    /**
     * Method which returns a list of all the pieces on board
     * @return: The list of all Pieces on board
     */
    public List<Piece> getPieceOnBoard();
    
    /**
     * Method which applies the move if its possible
     * @param move: The move that might be applied
     * @return: A boolean indicating if the move has been applied
     */
    public boolean move(MoveInfoImpl move);
    
    /**
     * Method which returns the last applied move
     * @return: The last applied move
     */
    public MoveInfoImpl getLast();
    
    /**
     * Method that returns a certain square on the chessboard
     * @param p: The point of the chessboard
     * @return: The piece (or null) located in the given point on the chessboard
     */
    public Piece getSquare(Point p);
    
    /**
     * Method that returns simulates a given move on the chessboard
     * @param move: The move which will be performed
     * @return: The eaten piece (or null)
     */
    public Piece simulateMove(MoveInfoImpl move);
    
    /**
     * Method that returns undo a given move on the chessboard
     * @param move: The move which will be performed
     * @param eaten: The piece which has been eaten (or null)
     */
    public void undoMove(MoveInfoImpl move, Piece eaten, MoveInfoImpl previousMove);
}
