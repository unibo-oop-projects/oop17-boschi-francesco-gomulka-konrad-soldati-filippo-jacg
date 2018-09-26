package justAnotherChessGame.model;

import java.util.List;

import justAnotherChessGame.AI.DumbAI;
import justAnotherChessGame.util.GameResult;
import justAnotherChessGame.util.Point;

/**
 * Class representing an AI players which uses the simplest AI possible (random legal moves).
 */
public class SimpleAIPlayer extends Player {
    private ChessboardModel cb;

    /**
     * Constructor of the AI player.
     * @param color is the players color.
     */
    public SimpleAIPlayer(boolean color) {
        super(color);
    }

    /**
     * Method which notifies a given move to the controller.
     * @param m is the move which has to be notified to the controller.
     */
    public void notifyMove(MoveInfoImpl m) {
        cb = game.getCurrentBoard();
        if(game.nextColor() == color) {
            game.requestMove(DumbAI.getMove(cb, color));
        }
    }

    /**
     * Setter of the players game.
     * @param gameModel is the current game.
     */
    @Override
    public void setGame(GameModel gm){
        super.setGame(gm);
        cb = gm.getCurrentBoard();
    }

    @Override
    public void requestMove(MoveInfoImpl m) {
        //TODO: I think that the AI should be the player himself, so I don't like the current interface :(
        return;
    }

    @Override
    public List<MoveInfoImpl> possibleMoves(Point p) {
        //TODO: refer to requestMove. No AI should ask player about stuff
        return null;
    }

    @Override
    public void notifyResult(GameResult result) {
        // We don't care about the result, as game is simply over now
    }

    @Override
    public List<MoveInfoImpl> getMoveHistory() {
        // TODO Auto-generated method stub
        return null;
    }

}
