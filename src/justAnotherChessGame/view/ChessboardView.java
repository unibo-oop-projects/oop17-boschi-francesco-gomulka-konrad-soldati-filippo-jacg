package justAnotherChessGame.view;

import justAnotherChessGame.model.MoveInfoImpl;
import justAnotherChessGame.model.Piece;

/**
 * Class used to create the view of the chessboard.
 */
public interface ChessboardView {
    
    /**
     * Function used to define the typical start position of all the pieces in a chessboard.
     */
    public void defineStartPositions();
    
    /**
     * Function used to disable all spaces.
     */
    public void disabelAllSpaces();
    
    /**
     * Function used to perform a move on the chessboard.
     * @param move: The move that is performed.
     */
    public void drawMove(MoveInfoImpl move);
    
    /**
     * Function used to add a piece to the chessboard.
     * @param x: The first coordinate of the piece.
     * @param y: The second coordinate of the piece.
     * @param p: The piece.
     */
    public void addPiece(int x, int y, Piece p);
    
    /**
     * Function used to get the matrix containing the chessboard elements.
     * @return: The chessboard matrix.
     */
    public BoxView[][] getTable();
}
