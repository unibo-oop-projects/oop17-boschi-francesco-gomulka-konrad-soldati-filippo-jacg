package justAnotherChessGame.controller;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javafx.util.Pair;
import justAnotherChessGame.model.Bishop;
import justAnotherChessGame.model.ChessboardModel;
import justAnotherChessGame.model.GameModel;
import justAnotherChessGame.model.King;
import justAnotherChessGame.model.Knight;
import justAnotherChessGame.model.MoveInfo;
import justAnotherChessGame.model.Pawn;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.model.Queen;
import justAnotherChessGame.model.Rook;
import justAnotherChessGame.model.MovesChecker;
import justAnotherChessGame.util.FileManagement;
import justAnotherChessGame.util.Point;
import justAnotherChessGame.view.BoxView;
import justAnotherChessGame.view.CheckMateView;
import justAnotherChessGame.view.ChessboardView;
import justAnotherChessGame.view.GameView;
import justAnotherChessGame.view.PiecePromotionView;
import justAnotherChessGame.model.Player;

public final class BoardController {
	//TODO: make this private and use accordingly
	public static Player whitePlayer;
	public static Player blackPlayer;
	
	//TODO: make non static reference
	public static ChessboardView cb;
	
	//TODO: no longer use statically
    private static BoxView clickedSpace;
    private static List<BoxView> reachableSpaces = new ArrayList<BoxView>();
    
    public static void logClicked(final int index) {
        GameView.createLogView();
    }
    
    public static void defineStartPositions() {
        // white pieces
        cb.addPiece( 0, 0, new Rook(true, 0, 0) );
        cb.addPiece( 1, 0, new Knight(true, 1, 0) );
        cb.addPiece( 2, 0, new Bishop(true, 2, 0) );
        cb.addPiece( 3, 0, new Queen(true, 3, 0) );
        cb.addPiece( 4, 0, new King(true, 4, 0) );
        cb.addPiece( 5, 0, new Bishop(true, 5, 0) );
        cb.addPiece( 6, 0, new Knight(true, 6, 0) );
        cb.addPiece( 7, 0, new Rook(true, 7, 0) );
        for (int i = 0; i < 8; i++) {
            cb.addPiece(i, 1, new Pawn(true, i, 1) );
        }
        // black pieces
        cb.addPiece( 0, 7, new Rook(false, 0, 7) );
        cb.addPiece( 1, 7, new Knight(false, 1, 7) );
        cb.addPiece( 2, 7, new Bishop(false, 2, 7) );
        cb.addPiece( 3, 7, new Queen(false, 3, 7) );
        cb.addPiece( 4, 7, new King(false, 4, 7) );
        cb.addPiece( 5, 7, new Bishop(false, 5, 7) );
        cb.addPiece( 6, 7, new Knight(false, 6, 7) );
        cb.addPiece( 7, 7, new Rook(false, 7, 7) );
        for (int i = 0; i < 8; i++) {
            cb.addPiece( i, 6, new Pawn(false, i, 6));
        }
    }
    
    public static void loadPositions(final List<Piece>list, ChessboardView chessboard){
        for(final Piece x : list) {
            chessboard.addPiece(x.getX(), x.getY(), x);
        }
    }
    
    public static void onSpaceClicked(int x, int y, BoxView[][] chessboard) {
        final BoxView newSpace = chessboard[x][y];
        // if piece is selected
        //TODO: calls to getters within the same class?
        if (getClickedSpace() != null && getClickedSpace().getPiece() != null) {
        	Piece p = clickedSpace.getPiece();
        	//is this a promotion move?
        	Class<? extends Piece> promotion = MovesChecker.willPromote(p, new Point(x, y)) ? askForPromotion(p) : null;
        	MoveInfo move = new MoveInfo(new Point(getClickedSpace().getX(), getClickedSpace().getY()), new Point(x,y), promotion);
        	//if selected space has a piece
        	if(newSpace.hasPiece()) {
        		//if its an enemy piece
    	        if(!newSpace.getPiece().getColor().equals(p.getColor())){    	        	
    	        	if(reachableSpaces.contains(newSpace)){
    	        		Player owner = p.isWhite() ? whitePlayer : blackPlayer;
    	        		owner.requestMove(move);
        	        	BoardController.ClickedSpace(null);
        	        	for(BoxView res : reachableSpaces) {
        	        		res.notReachableBox();
                        }
    	        	} else {
    	        		BoardController.ClickedSpace(null);
        	        	for(BoxView res : reachableSpaces) {
                            res.notReachableBox();
                        }
    	        	}
    	        } else {
    	        	//if its an ally
    	        	BoardController.ClickedSpace(null);
    	        	for(BoxView res : reachableSpaces) {
    	        		res.notReachableBox();
    	        	}
    	        }     		
        	}
        	//TODO: else ifs are not handled in a very smart way, so the same code is repeated twice!
        	//selected space is empty
	        else if(reachableSpaces.contains(newSpace)){
	        	//notifies the player about the move request
        		Player owner = (clickedSpace.getPiece().isWhite()) ? whitePlayer : blackPlayer;
        		owner.requestMove(move);
	        	BoardController.ClickedSpace(null);
	        	for(BoxView res : reachableSpaces) {
                    res.notReachableBox();
                }
        	}
        }
        //no piece was selected
        else{
            //if there's a piece on the selected square when no active square, you can move it!
            if (chessboard[x][y].hasPiece()){
                for(BoxView res : reachableSpaces) {
                    res.notReachableBox();
                }
                reachableSpaces.clear();
                Piece pi = chessboard[x][y].getPiece();
                // ask the owner of the piece about the possible moves
                Player owner = (pi.isWhite()) ? whitePlayer : blackPlayer;
                for(MoveInfo res : owner.possibleMoves(new Point(newSpace.getX(), newSpace.getY()))){
                	Point p = res.getTo();
                    chessboard[p.getX()][p.getY()].reachableBox();
                    reachableSpaces.add(chessboard[p.getX()][p.getY()]);
                }
                //make active square clicked square
                BoardController.ClickedSpace(chessboard[x][y]);
            }
        }
    }
    
    public static void callCheckMate(boolean color) {
        CheckMateView.showCheckMateView(color);
    }
    
    public static void drawMove(BoxView[][] chessboard,MoveInfo move) {
    	Point from = move.getFrom();
    	Point to = move.getTo();
    	chessboard[to.getX()][to.getY()].drawPiece(chessboard[from.getX()][from.getY()].getPiece());
    	chessboard[from.getX()][from.getY()].drawPiece(null);
    	// if that's a promotion
    	Class<? extends Piece> promo = move.getPromotion();
    	if(promo != null) {
    		Piece oldP = chessboard[to.getX()][to.getY()].getPiece();
    		try {
    			Piece newP = promo.getConstructor(boolean.class).newInstance(oldP.getColor());
    			chessboard[to.getX()][to.getY()].drawPiece(newP);
    		} catch (Exception e) {
    			System.out.println(e.getMessage());
    		}
    	}
    }
    
    public static Class<? extends Piece> askForPromotion(Piece p) {
    	return PiecePromotionView.showPromotionView(p.isWhite());
    }
    
    public static void saveGame(File file) {
        //TODO: do without game
    	//FileManagement.saveOnFile(file, Game.getIstance().getHistory());
    }
    
    private static void ClickedSpace(final BoxView s){
       
        // Remove style from old active space
        if (BoardController.getClickedSpace() != null) {
            BoardController.getClickedSpace().deselectBox();
        }

        BoardController.setClickedSpace(s);

        // Add style to new active space
        if (BoardController.getClickedSpace() != null) {
            BoardController.getClickedSpace().selectBox();

        }
    }
    
    public static void addTakenpiece(Piece p) {
        GameView.addTakenpiece(p);
    }
    
    public static BoxView getClickedSpace() {
        return BoardController.clickedSpace;
    }
    
    private static void setClickedSpace(BoxView b) {
        BoardController.clickedSpace = b;
    }

	public static void notifyMove(MoveInfo m) {
		Point from = m.getFrom();
		Piece p = cb.getTable()[from.getX()][from.getY()].getPiece();
		GameView.addLog(p, m);
		drawMove(cb.getTable(), m);
	}
}
