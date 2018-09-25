package justAnotherChessGame.view;

import justAnotherChessGame.model.MoveInfoImpl;
import justAnotherChessGame.model.Piece;

/**
 * Interface used to create the game view.
 */
public interface GameView {
        
    /**
     * Function used to start and stop timers.
     */
    public void changeTimerState();
    
    /**
     * Function used to resize all the graphic components of the game view.
     */
    public void resize();
    
    /**
     * Function used to increment the counter of a piece when taken.
     * @param p
     */
    public void addTakenpiece(Piece p);
    
    /**
     * Function used to add a move to the log on the left part of the game view.
     * @param p: Piece moved.
     * @param m: Move performed.
     */
    public void addLog(Piece p, MoveInfoImpl m);
    
    /**
     * Function used to create the view when a user click on a log.
     * @param cb: The loaded chessboard.
     */
    public void createLogView(ChessboardViewImpl cb);
    
    
    /**
     * Method to completely stop both timers
     */
    public void stopTimers();
}
