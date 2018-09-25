package justAnotherChessGame.model;

import java.util.List;

import justAnotherChessGame.controller.Controller;
import justAnotherChessGame.util.GameResult;
import justAnotherChessGame.util.Point;

/**
 * Class representing a Real Player
 */
public class LocalPlayer extends Player {

    /**
     * Constructor of the local player
     * @param color: A boolean representing player pieces color
     */
    public LocalPlayer(boolean color) {
        super(color);
    }

    private boolean controlsBoard() {
        return controller != null;
    }
    private Controller controller;
    
    /**
     * Setter of the Controller relative to current player
     * @param c: The controller which will be applied to the current player
     */
    public void setController(Controller c) {
        System.out.println("set controller player");
        controller = c;
    }

    /**
     * Method which notifies a given move to the controller
     * @param m: The move which has to be notified to the controller
     */
    @Override
    public void notifyMove(MoveInfoImpl m) {
        //TODO: make async
        if(controlsBoard()) {
            //TODO: remove dbg print
            System.out.println("notifying move to bc");
            controller.notifyMove(m);
        }
    }

    /**
     * Method which request a certain move to the game
     * @param m: The move which has to be notified to the game
     */
    @Override
    public void requestMove(MoveInfoImpl m) {
        //TODO: make async
        game.requestMove(m);
    }

    /**
     * Method which returns a list of possible moves given a certain point
     * @param p: The point from which the moves have to start
     */
    @Override
    public List<MoveInfoImpl> possibleMoves(Point p) {
        return game.getValidMoves(p);
    }

    /**
     * TODO
     * Same as GameModel saveGame
     */
    @Override
    public List<MoveInfoImpl> getMoveHistory() {
        return game.getMoveHistory();
    }

    /**
     * Same as GameModel getList(int index)
     */
    public List<MoveInfoImpl> getList(int index){
        return this.game.getHistoryTill(index);
    }

    /**
     * Same as GameModel getMovesCount
     */
    public int getMoveCount(){
        return this.game.getMovesCount();
    }

    @Override
    public void notifyResult(GameResult result) {
        if(controller != null) {
            controller.notifyGameEnd(result);                 
        }
    }

}
