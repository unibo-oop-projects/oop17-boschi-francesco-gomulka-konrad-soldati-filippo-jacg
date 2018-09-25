package justAnotherChessGame.view;

import javafx.scene.control.ListView;
import justAnotherChessGame.model.MoveInfoImpl;
import justAnotherChessGame.model.Piece;

/**
 * Class used to create and manage all the game lists.
 */
public interface TakenListView {
    
    /**
     * Function used to get the list containing the game log.
     * @return: The log list.
     */
    public ListView<listMove> getLogList();
    
    /**
     * Function used to get the list of the white taken pieces.
     * @return: The white piece taken list.
     */
    public ListView<ChessPiece> getWhiteList();
    
    /**
     * Function used to get the list of the black taken pieces.
     * @return: The black piece taken list.
     */
    public ListView<ChessPiece> getBlackList();
    
    /**
     * Function used to add a piece to one of the two taken pieces list. The color is determined by the piece.
     * @param p: The piece that will be added.
     */
    public void addPiece(Piece p);
    
    /**
     * Function used to add a move to the log list.
     * @param p: The piece moved.
     * @param m: The move performed.
     */
    public void addLog(Piece p, MoveInfoImpl m);
}
