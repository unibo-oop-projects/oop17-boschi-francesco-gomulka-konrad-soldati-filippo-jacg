package justanotherchessgame.model;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import justanotherchessgame.util.GameResult;
import justanotherchessgame.util.Point;
import justanotherchessgame.ai.AIEngine;

public class AIPlayer extends Player {
    private ChessboardModel chessboard;
    private AIEngine ai;
    private boolean running;
    public AIPlayer(final boolean color, AIEngine ai) {
        super(color);
        this.ai = ai;
    }

    public final void notifyMove(final MoveInfo m) {
        chessboard.move(m);
        checkTurn();
    }
    
    public final void checkTurn() {
        // Nothing to do if there is the game's already over
        if(!running) {
            return;
        }
        if(getGame().nextColor() == this.getColor()) {
            CompletableFuture.supplyAsync(() -> ai.getMove(chessboard, this.getColor())).thenAccept(move -> {
                if(move != null) {
                    getGame().requestMove(move);
                } else {
                    System.out.println("IA doesn't know what to do now");
                }
            });
        }
    }

    @Override
    public final void setGame(final GameModel gm) {
        super.setGame(gm);
    }

    @Override
    public final void requestMove(final MoveInfo m) {
        //TODO: pattern to reuse code
        //AIs are not meant to request moves
        return;
    }

    @Override
    public final List<MoveInfo> possibleMoves(final Point p) {
        //TODO: pattern to reuse code
        return MovesChecker.possibleMoves(chessboard, p);
    }

    @Override
    public final List<MoveInfo> getMoveHistory() {
        //TODO: pattern to reuse code
        return game.getMoveHistory();
    }

    @Override
    public void notifyResult(final GameResult result) {
        // We don't care about the result, we just stop playing
        running = false;
    }

    @Override
    public void notifyStart() {
        // Gets current board and sets a flag to true
        running = true;
        chessboard = game.getCurrentBoard();
        checkTurn();
    }

}
