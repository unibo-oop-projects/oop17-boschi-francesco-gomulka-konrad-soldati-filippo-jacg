package justAnotherChessGame.model;

import java.io.Serializable;
import java.lang.reflect.Constructor;

import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.util.Point;

public class MoveInfo implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Point from, to;
    private Piece piece;
    
    //TODO: embed moved Pieces. This is import for both Moves reversing and move displaying...

    public MoveInfo(Point from, Point to) {
    	this.from = from;
    	this.to = to;    	
    }
    
    public void setPiece(Piece piece){
    	this.piece = piece;
    	
    	if(piece instanceof Pawn && to.getY() == (piece.isWhite() ? 7 : 0)) {
    		BoardController.trackMove(this);
    		BoardController.askForPromotion(from);
        	BoardController.untrackMove();
    	}
    }
    
	public String toString(){
        return (getCharLabel(from.getX()+1) + (from.getX()+1) + " to " + getCharLabel(to.getX()+1) + (to.getY()+1)); 
    }
	
	public void promotePiece(Point p,Boolean color,Class<? extends Piece> newc){
        Object newp = null;
		try {
			Constructor<? extends Piece> constr = newc.getConstructor(Boolean.TYPE, Integer.TYPE,Integer.TYPE);
			newp = constr.newInstance(color,p.x,p.y);
		} catch(Exception e) {
	       	 System.out.println(e.getMessage());
        }
		piece = (Piece)newp;
    }
	
	public final Piece getPiece(){
        return piece;
    }
	 
    public final Point getFrom(){
        return from;
    }
    
    public final Point getTo(){
        return to;
    }
    
    // Convert x position into letter
    private String getCharLabel(final int i) {
        return i > 0 && i < 27 ? String.valueOf((char)(i + 64)) : null;
    }
    
    //TODO: convert to some standard formats
}
