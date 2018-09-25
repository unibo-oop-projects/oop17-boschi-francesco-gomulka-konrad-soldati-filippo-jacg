package justAnotherChessGame.model;

import java.util.List;

import justAnotherChessGame.AI.MinMaxAI;
import justAnotherChessGame.util.GameResult;
import justAnotherChessGame.util.Point;

//This players uses the simplest AI possible (random legal moves)

public class MinMaxAIPlayer extends Player {
    private ChessboardModel cb;
    public MinMaxAIPlayer(boolean color) {
        super(color);
    }

    public void notifyMove(MoveInfoImpl m) {
        cb = game.getCurrentBoard();
        if(game.nextColor() == color) {
            game.requestMove(MinMaxAI.getMove(cb, color));
        }
    }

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
    public List<MoveInfoImpl> getMoveHistory() {
        return null;
        //TODO: same as above, except that I think this should be done completely differently 
    }

    @Override
    public void notifyResult(GameResult result) {

    }

}
