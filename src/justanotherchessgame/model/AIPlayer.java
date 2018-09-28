package justanotherchessgame.model;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import justanotherchessgame.util.GameResult;
import justanotherchessgame.util.Point;
import justanotherchessgame.ai.AIEngine;
import justanotherchessgame.ai.MinMaxAI;

public class AIPlayer extends Player {
    private ChessboardModel cb;
    private AIEngine ai;
    public AIPlayer(final boolean color, AIEngine ai) {
        super(color);
        this.ai = ai;
    }

    public final void notifyMove(final MoveInfo m) {
        cb.move(m);
        checkTurn();
    }
    
    public final void checkTurn() {
        if(getGame().nextColor() == this.getColor()) {
            CompletableFuture.supplyAsync(() -> ai.getMove(cb, this.getColor())).thenAccept(move -> getGame().requestMove(move));
        }
    }

    @Override
    public final void setGame(final GameModel gm) {
        super.setGame(gm);
        cb = gm.getCurrentBoard();
        checkTurn();
    }

    @Override
    public final void requestMove(final MoveInfo m) {
        //TODO: I think that the AI should be the player himself, so I don't like the current interface :(
    }

    @Override
    public final List<MoveInfo> possibleMoves(final Point p) {
        //TODO: refer to requestMove. No AI should ask player about stuff
        return null;
    }

    @Override
    public final List<MoveInfo> getMoveHistory() {
        return null;
        //TODO: same as above, except that I think this should be done completely differently 
    }

    @Override
    public void notifyResult(final GameResult result) {

    }

}
