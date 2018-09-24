package justAnotherChessGame.model;

import justAnotherChessGame.util.Point;

/**
 * Class representing a move on the chessboard
 */
public class MoveInfo {
    private Point from, to;
    private Class<? extends Piece> promotedPiece = null;
    //TODO: embed moved Pieces. This is import for both Moves reversing and move displaying...

    /**
     * Contructor of the move
     * @param from: The starting point of the move
     * @param to: The ending point of the move
     */
    public MoveInfo(Point from, Point to) {
        this.from = from;
        this.to = to;
    }
    
    /**
     * Contructor of the move which includes a pawn promotion
     * @param from: The starting point of the move
     * @param to: The ending point of the move
     * @param promotion: The new class of the pawn
     */
    public MoveInfo(Point from, Point to, Class<? extends Piece> promotion) {
        this(from, to);
        promotedPiece = promotion;
    }    

    /**
     * Setter of the new class of the promoted pawn
     * @param promotion: The new class of the pawn
     */
    public void setPromotion(Class<? extends Piece> type) {
        // TODO: throw if setting a non null move?
        if(promotedPiece != null) {
            return;
        }
        promotedPiece = type;
    }
    
    /**
     * Getter of the new class of the promoted pawn
     * @return: The new class of the pawn
     */
    public Class<? extends Piece> getPromotion(){
        return promotedPiece;
    }

    /**
     * Method which returns the move as a string
     * @return: The move as a string
     */
    public String toString(){
        return (getCharLabel(from.getX()+1) + (from.getY()+1) + " to " + getCharLabel(to.getX()+1) + (to.getY()+1)) + (promotedPiece != null ? " promotes to " + promotedPiece.getName() : ""); 
    }

    /**
     * Getter of the from point
     * @return: The staring point of the move
     */
    public final Point getFrom(){
        return from;
    }

    /**
     * Getter of the to point
     * @return: The finish point of the move
     */
    public final Point getTo(){
        return to;
    }

    // Convert x position into letter
    private String getCharLabel(final int i) {
        return i > 0 && i < 27 ? String.valueOf((char)(i + 64)) : null;
    }

    //TODO: convert to some standard formats
}
