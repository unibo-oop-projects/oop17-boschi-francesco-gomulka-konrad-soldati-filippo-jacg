package justanotherchessgame.model;

import java.util.List;

import justanotherchessgame.controller.Controller;
import justanotherchessgame.util.GameResult;
import justanotherchessgame.util.Point;

/**
 * Class representing a Real Player.
 */
public class LocalPlayer extends Player {

    private Controller controller;
    
    /**
     * Constructor of the local player.
     * @param color is a boolean representing player pieces color.
     */
    public LocalPlayer(final boolean color) {
        super(color);
    }

    private boolean controlsBoard() {
        return controller != null;
    }
    
    /**
     * Setter of the Controller relative to current player.
     * @param c is the controller which will be applied to the current player
     */
    public void setController(final Controller c) {
        System.out.println("set controller player");
        controller = c;
    }

    /**
     * Method which notifies a given move to the controller.
     * @param m is the move which has to be notified to the controller.
     */
    @Override
    public void notifyMove(final MoveInfoImpl m) {
        //TODO: make async
        if(controlsBoard()) {
            //TODO: remove dbg print
            System.out.println("notifying move to bc");
            controller.notifyMove(m);
        }
    }

    /**
     * Method which request a certain move to the game.
     * @param m is the move which has to be notified to the game.
     */
    @Override
    public void requestMove(final MoveInfoImpl m) {
        //TODO: make async
        game.requestMove(m);
    }

    /**
     * Method which returns a list of possible moves given a certain point
     * @param p is the point from which the moves have to start
     */
    @Override
    public List<MoveInfoImpl> possibleMoves(final Point p) {
        return game.getValidMoves(p);
    }

    @Override
    public final List<MoveInfoImpl> getMoveHistory() {
        return game.getMoveHistory();
    }


    public final List<MoveInfoImpl> getList(final int index) {
        return this.game.getHistoryTill(index);
    }

    public final int getMoveCount() {
        return this.game.getMovesCount();
    }

    @Override
    public final void notifyResult(final GameResult result) {
        if(controller != null) {
            controller.notifyGameEnd(result);                 
        }
    }

}
