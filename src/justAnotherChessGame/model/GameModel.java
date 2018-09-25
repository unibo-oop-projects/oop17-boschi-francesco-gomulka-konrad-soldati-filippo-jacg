package justAnotherChessGame.model;

import justAnotherChessGame.util.GameResult;
import justAnotherChessGame.util.Point;

import java.util.ArrayList;
import java.util.List;

import justAnotherChessGame.model.ChessboardModelImpl;

/*
 * TODO: this should extend some interface,
 * as we need a skeleton for the different game modes.
 * The Game model represents the status of the game being played.
 * It contains the Chessboard and the moves history. It also must
 * contain reference to the players, so to notify them about the game
 * progress.
 * Core methods identified so far:
 * 		requestMove(Move m):	 receives some move request, which must be validated.
 * 								if performed successfully, must notify players
 * 		getValidMoves(Square s):	in which Locations can I actually move starting from s?
 * 									returns a list of moves
 */

/**
 * The Game model represents the status of the game being played.
 * It contains the Chessboard and the moves history. It also must
 * contain reference to the players, so to notify them about the game
 * progress.
 */
public class GameModel {
    // Private variables
    private Player whitePlayer;
    private Player blackPlayer;
    private ChessboardModelImpl board;
    private MovesHistory history;
    private boolean running;
    
    /**
     * Constructor of the Game Model
     * @param white: The instance of the White player
     * @param black: The instance of the Black player
     */
    public GameModel(Player white, Player black) {
        history = new MovesHistory();
        // Builds chessboard as default one
        board = new ChessboardModelImpl(true);
        whitePlayer = white;
        blackPlayer = black;
        // Must be done last, in order to allow players to ask abour game informations
        whitePlayer.setGame(this);
        blackPlayer.setGame(this);
        // The game is currently running
        running = true;
    }
    /**
     * Method which returns the color of the next expected player
     * @return: A boolean representing the next expected player
     */
    public boolean nextColor() {
        return history.nextColor();
    }
    
    /**
     * Method which requests a certain move on the chessboard
     * @param m: The move which is requested
     */
    public void requestMove(MoveInfo m) {
        // If game is over, ignore request
        if(!running) {
            return;
        }
        System.out.println("requested " + m);
        // If move is outside board
        if(!m.getTo().onBoard() || !m.getFrom().onBoard()) {
            return;
        }
        //Check turn validity
        if(board.getSquare(m.getFrom()).isWhite() != history.nextColor()) {
            return;
        }
        //TODO: add security checks
        if(board.move(m)) {
            history.addMove(m);
            //notifies white and black separately
            whitePlayer.notifyMove(m);
            blackPlayer.notifyMove(m);				
            //TODO: add threefold repetition
            //Check for stalemate/checkmate
            checkGameEnd();
        }else {
            //TODO: Shall we do anything when game gets a bad request?
        }
    }
    /**
     * Method that checks if the game should end now and eventually ends it.
     */
    private void checkGameEnd() {
        // Are there any moves available now?
        boolean hasMoves = false;
        for(Piece p : board.getPieceOnBoard()) {
            if(p.isWhite() == nextColor()) {
                if(MovesChecker.possibleMoves(board, p.getPoint()).size() > 0) {
                    hasMoves = true;
                    break;
                }
            }
        }
        // Either checkmate or stalemate
        if(hasMoves == false) {
            if(MovesChecker.kingCheck(board, board.getKing(nextColor()).getPoint(), nextColor())) {
                // it's a checkmate
                whitePlayer.notifyResult(nextColor() ? GameResult.BLACK_WIN : GameResult.WHITE_WIN);
                blackPlayer.notifyResult(nextColor() ? GameResult.BLACK_WIN : GameResult.WHITE_WIN);
            } else {
                // It's a stalemate
                whitePlayer.notifyResult(GameResult.STALEMATE);
                blackPlayer.notifyResult(GameResult.STALEMATE);
            }
            // Updates game status
            running = false;
        }
    }
    
    /**
     * Method which returns a list of possible moves given a certain point
     * @param p: The point from which the moves will be calculated
     * @return: A list of all the possible moves from the given point
     */
    public List<MoveInfo> getValidMoves(Point p){
        //Only if proper turn
        Piece pi = board.getSquare(p);
        if(pi == null || pi.color != history.nextColor()) {
            return new ArrayList<MoveInfo>();
        }
        return MovesChecker.possibleMoves(board, p);
    }

    /**
     * A method which returns the currently used board
     * @return: The currently used board
     */
    public ChessboardModelImpl getCurrentBoard() {
        return new ChessboardModelImpl(history.getMoves());
    }

    /**
     * Method which returns all the performed moves during this game
     * @return: The list of all performed moves
     */
    public List<MoveInfo> getMoveHistory() {
        return history.getMoves();
    }

    /**
     * Method which loads a game from a list of moves
     * @param moves: The list of all moves which have ti be applied
     */
    public void loadGame(List<MoveInfo> moves) {       
        for(MoveInfo m : moves) {
            requestMove(m);
        }
    }

    /**
     * Method which returns all the performed moves during this game until a certain point
     * @param index: The index of the last move which has to be returned
     * @return: A list of all the performed moves during this game until a certain point
     */
    public List<MoveInfo> getHistoryTill(int index){
        return history.getMovesTill(index);
    }

    /**
     * Method which returns the number of all performed moves during this game
     * @return: An int representing the number of performed moves during current game
     */
    public int getMovesCount() {
        return this.history.getMoves().size();
    }
}
