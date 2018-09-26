package justanotherchessgame.model;

import java.util.List;

import justanotherchessgame.util.GameResult;
import justanotherchessgame.util.Point;
import justanotherchessgame.ai.MinMaxAI;

//This players uses the simplest AI possible (random legal moves)

public class MinMaxAIPlayer extends Player {
    private ChessboardModel cb;
    public MinMaxAIPlayer(final boolean color) {
        super(color);
    }

    public final void notifyMove(final MoveInfoImpl m) {
        cb = game.getCurrentBoard();
        if(game.nextColor() == color) {
            game.requestMove(MinMaxAI.getMove(cb, color));
        }
    }

    @Override
    public final void setGame(final GameModel gm) {
        super.setGame(gm);
        cb = gm.getCurrentBoard();
    }

    @Override
    public final void requestMove(final MoveInfoImpl m) {
        //TODO: I think that the AI should be the player himself, so I don't like the current interface :(
        return;
    }

    @Override
    public final List<MoveInfoImpl> possibleMoves(final Point p) {
        //TODO: refer to requestMove. No AI should ask player about stuff
        return null;
    }

    @Override
    public final List<MoveInfoImpl> getMoveHistory() {
        return null;
        //TODO: same as above, except that I think this should be done completely differently 
    }

    @Override
    public void notifyResult(final GameResult result) {

    }

}
