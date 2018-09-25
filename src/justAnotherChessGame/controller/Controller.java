package justAnotherChessGame.controller;

import java.io.File;
import justAnotherChessGame.model.MoveInfoImpl;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.view.BoxView;
import justAnotherChessGame.util.GameResult;

/**
 * Interface used to create the controller: the entity used to communicate between localPlayer and view.
 */
public interface Controller {

    /**
     * Function used to create the view of the chessboard when the user click on a log.
     * @param index: the index used to identify the log.
     */
    public void logClicked(int index);

    /**
     * Function used to manage the click on a chessboard cell.
     * @param x: The first coordinate of the cell clicked.
     * @param y: The second coordinate of the cell clicked.
     */
    public void onSpaceClicked(int x, int y);

    /**
     * Function used to set all the reachable boxes as unreachable, updating the list and their CSS.
     */
    public void deselect();

    /**
     * Function used when a Pawn reaches the end of the chessboard and must be promoted.
     * @param p: The pawn that will be promoted.
     * @return: The piece chosen by the user.
     */
    public Class<? extends Piece> askForPromotion(Piece p);

    /**
     * Function used to save the game.
     * @param file: The output file.
     */
    public void saveGame(File file);

    /**
     * Function used to update the view when a piece is taken.
     * @param p: The piece taken.
     */
    public void addTakenpiece(Piece p);

    /**
     * Function used to get the clicked space
     * @return: The last clicked space.
     */
    public BoxView getClickedSpace();

    /**
     * Function that notifies about a move being done, in order to update the view accordingly.
     * @param m: The move performed.
     */
    public void notifyMove(MoveInfoImpl m);
    
    /*
     * Function that notifies the controller that the game has ended
     */
    public void notifyGameEnd(GameResult result);

    /**
     * Function used to know if the game has been saved  afer the last move performed.
     * @return: A boolean indicating if is already saved.
     */
    public boolean getSaved();

    /**
     * Function used to set the game as saved.
     */
    public void setSaved();
}
