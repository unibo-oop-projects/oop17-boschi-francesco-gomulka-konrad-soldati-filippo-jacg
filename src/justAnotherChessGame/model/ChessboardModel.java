package justAnotherChessGame.model;


import java.util.ArrayList;
import java.util.List;

import javafx.util.Pair;
import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.util.Point;

public class ChessboardModel {
    private final static int BOARD_SIZE = 8;
    private static Piece[][] board;
    private static King wking;
    private static King bking;
    
    public ChessboardModel(){
        board = new Piece[BOARD_SIZE][BOARD_SIZE];
    }
    
    public Piece[][] getBoard() {
        return board;
    }
    
    public King getKing(boolean white){
        if(white) {
            return wking;
        }
        return bking;
    }
    
    public ChessboardModel setStartingBoard() {
        //Assumes that a canonical board has a BOARD_SIZE of 8.
        //TODO: either generalize everything or leave this as is
        ChessboardModel board = new ChessboardModel();
        //For each color
        for(int player = 0; player < 2; player++) {
            boolean color = player == 0 ? true : false;
            //Insert pawns
            for(int c = 0; c < BOARD_SIZE; c++) {
                board.addPiece(new Pawn(color, -1, -1), c, color ? 1 : 6);
            }
            //Insert rooks
            board.addPiece(new Rook(color, -1, -1), 0, color ? 0 : 7);
            board.addPiece(new Rook(color, -1, -1), 7, color ? 0 : 7);
            //Insert knights
            board.addPiece(new Knight(color, -1, -1), 1, color ? 0 : 7);
            board.addPiece(new Knight(color, -1, -1), 6, color ? 0 : 7);
            //Insert bishop
            board.addPiece(new Bishop(color, -1, -1), 2, color ? 0 : 7);
            board.addPiece(new Bishop(color, -1, -1), 5, color ? 0 : 7);
            //Insert queen and king
            board.addPiece(new Queen(color, -1, -1), 3, color ? 0 : 7);
            if(color) {
                board.addPiece(wking = new King(color, -1, -1), 4, color ? 0 : 7);
            } else{
                board.addPiece(bking = new King(color, -1, -1), 4, color ? 0 : 7);
            }
        }
        return board;
    }
    
    protected boolean addPiece(Piece p, int x, int y) {
        // If the board is not empty, the piece cannot be added accordingly.
        if(board[x][y] != null) {
            return false;
        }
        
        p.setX(x);
        p.setY(y);
        board[x][y] = p;
        //TODO: maintain position of some pieces, such as Kings and Knights
        return true;
    }
    
    public List<Piece> getPieceOnBoard(){
        List<Piece> result = new ArrayList<Piece>();
        for(int i = 0; i < BOARD_SIZE; i++) {
            for(int j = 0; j < BOARD_SIZE; j++) {
                if(board[i][j] != null) {
                    result.add(board[i][j]);
                }
            }
        }
        return result;
    }
    
    /*
     * If possible, applies a move on the chessboard
     */
    public boolean move(MoveInfo move){
        // If move is legal, perform it
        if(MovesChecker.isLegal(this, move)) {
            applyMove(move);
            return true;
        } else {
            //TODO: consider logging wrong moves somewhere
            return false;
        }
    }
    //Given a legal move, applies it to the chessboard
    private void applyMove(MoveInfo move) {
    	//we update board positions
    	Point from = move.getFrom();
    	Point to = move.getTo();
    	//TODO: track/untrack feature
    	Piece p = board[from.getX()][from.getY()];
    	//untrack + track
    	p.setPoint(to);
    	board[to.getX()][to.getY()] = p;
    	//untrack
    	board[from.getX()][from.getY()] = null;
    }
    
    private void track(Piece p) {
    	// If piece is not interesting
    	if(toTrack(p) == false) {
    		return;
    	}
    }
    private void untrack(Piece p) {
    	// If piece is not interesting
    	if(toTrack(p) == false) {
    		return;
    	}
    	//TODO: positions[p.Type].remove(p.Point);
    }
    
    //Track non-null Kings only
    //TODO: track knights?
    private boolean toTrack(Piece p) {
    	return p != null && p instanceof King;
    }
    
    //TODO: this should be deprecated
    public Piece getSquare(int x, int y) {
        return board[x][y];
    }
    
    public Piece getSquare(Point p) {
        return board[p.getX()][p.getY()];
    }
}
