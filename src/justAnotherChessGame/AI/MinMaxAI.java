package justAnotherChessGame.AI;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import justAnotherChessGame.model.ChessboardModel;
import justAnotherChessGame.model.MoveInfo;
import justAnotherChessGame.model.MovesChecker;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.model.Pawn;
import justAnotherChessGame.model.Bishop;
import justAnotherChessGame.model.Knight;
import justAnotherChessGame.model.Rook;
import justAnotherChessGame.model.Queen;
import justAnotherChessGame.model.King;
import sun.reflect.generics.reflectiveObjects.NotImplementedException;

public class MinMaxAI {
    public static MoveInfo getMove(final ChessboardModel cb, final boolean color) {
        MinMaxSol best = bestMoveNM(cb, color, 3);
        System.out.println(best.getScore() + " - " + best.getMove());
        return best.getMove();
    }
    private static class MinMaxSol{
        private double score;
        private MoveInfo move;
        public MinMaxSol(final double score, final MoveInfo move) {
            this.score = score;
            this.move = move;
        }
        public double getScore() {
            return score;
        }
        public MoveInfo getMove() {
            return move;
        }
        public void setScore(final double d) {
            score = d;
        }
    }

    //Basic negamax with fixed depth implementation
    private static MinMaxSol bestMoveNM(ChessboardModel cb, boolean color, int depth) {
        // If depth 0, we simply return current board's score
        if(depth == 0) {
            //TODO: avoid returning null
            return new MinMaxSol(evaluate(cb, color), null);
        }
        // We recur deeper
        MinMaxSol best = new MinMaxSol(Double.NEGATIVE_INFINITY, null);
        List<MinMaxSol> choices = new ArrayList<MinMaxSol>();
        for(Piece p : cb.getPieceOnBoard()){
            // We skip unwanted pieces
            if(p.isWhite() != color) {
                continue;
            }
            for(MoveInfo m : MovesChecker.possibleMoves(cb, p.getPoint())) {
                //TODO: make methods to update boards without checks
                Piece[][] board = cb.getBoard();
                Piece hold = cb.getSquare(m.getTo());
                // Move piece
                p.setPoint(m.getTo());
                board[m.getTo().getX()][m.getTo().getY()] = p;
                board[m.getFrom().getX()][m.getFrom().getY()] = null;
                // MinMaxRecursion
                MinMaxSol tmp = bestMoveNM(cb, !color, depth-1);
                tmp.setScore(-tmp.getScore());
                //Place pieces back
                p.setPoint(m.getFrom());
                board[m.getFrom().getX()][m.getFrom().getY()] = p;
                board[m.getTo().getX()][m.getTo().getY()] = hold;
                // If move is better 
                if(best == null || tmp.getScore() > best.getScore()) {
                    best = tmp;
                    choices.clear();
                }
                if (tmp.getScore() == best.getScore()) {
                    //We add some salt by considering equal moves randomly
                    choices.add(new MinMaxSol(best.getScore(), m));
                }
            }
        }
        // If no moves are available, current player has lost / draw
        // TODO: handle this better
        if(choices.isEmpty()) {
            // best = (-INF, null)
            return best;
        }
        return choices.get(new Random().nextInt(choices.size()));
    }
    // Basic evaluation, only piece values
    private static double evaluate(ChessboardModel cb, boolean color) {
        double score = 0;
        for(Piece p : cb.getPieceOnBoard()){
            if(p.isWhite() == color) {
                score += valueOf(p);
            } else {
                score -= valueOf(p);
            }
        }
        return score;
    }

    //TODO: make fancier?
    private static double valueOf(Piece p) {
        if(p instanceof Pawn) {
            return 10;
        } else if(p instanceof Bishop || p instanceof Knight) {
            return 30;
        } else if(p instanceof Rook) {
            return 50;
        } else if(p instanceof Queen) {
            return 100;
        } else if(p instanceof King) {
            return 1000;
        } else {
            return 0;
            //TODO: throw NotImplementedException();
        }
    }
}
