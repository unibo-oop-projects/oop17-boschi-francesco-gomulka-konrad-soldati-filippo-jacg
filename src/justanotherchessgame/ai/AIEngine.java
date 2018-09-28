package justanotherchessgame.ai;

import justanotherchessgame.model.ChessboardModel;
import justanotherchessgame.model.MoveInfo;

public interface AIEngine {
    /**
     * Method that produces a valid move for a given player on a given chessboard
     * @param chessboard: The chessboard state
     * @param color: The player that has to move
     * @return The move found by the engine. Can be null.
     */
    public MoveInfo getMove(ChessboardModel chessboard, final boolean color);
}
