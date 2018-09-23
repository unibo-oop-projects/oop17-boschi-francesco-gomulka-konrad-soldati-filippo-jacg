package justAnotherChessGame.model;

import java.io.Serializable;
import justAnotherChessGame.util.Point;

public class MoveInfo implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Point from, to;
    private Class<? extends Piece> promotedPiece = null;
    private boolean enpassant = false;
    //TODO: embed moved Pieces. This is import for both Moves reversing and move displaying...

    public MoveInfo(Point from, Point to) {
        this.from = from;
        this.to = to;
    }
    
    public MoveInfo(Point from, Point to, Class<? extends Piece> promotion) {
        this(from, to);
        promotedPiece = promotion;
    }    
    
    public void setEnPassant(boolean enpassant) {
        this.enpassant = enpassant;
    }
    
    public boolean getEnPassant() {
        return enpassant;
    }   

    public void setPromotion(Class<? extends Piece> type) {
        // TODO: throw if setting a non null move?
        if(promotedPiece != null) {
            return;
        }
        promotedPiece = type;
    }
    
    public Class<? extends Piece> getPromotion(){
        return promotedPiece;
    }
    
    public static boolean canEnpassant(Point lastfrom, Point lastto, Piece p) {
        if(Math.abs(Point.subtract(lastto, lastfrom).getY()) > 1 && p instanceof Pawn) {
            return true;
        }
        return false;
    }


    public String toString(){
        return (getCharLabel(from.getX()+1) + (from.getY()+1) + " to " + getCharLabel(to.getX()+1) + (to.getY()+1)) + (promotedPiece != null ? " promotes to " + promotedPiece.getName() : ""); 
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
