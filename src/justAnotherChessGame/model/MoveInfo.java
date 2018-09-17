package justAnotherChessGame.model;

import java.io.Serializable;
import justAnotherChessGame.util.Point;

public class MoveInfo implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Point from, to;
    
    //TODO: embed moved Pieces. This is import for both Moves reversing and move displaying...

    public MoveInfo(final int oldX, final int oldY, final int newX, final int newY) {
        from = new Point(oldX, oldY);
        to = new Point(newX, newY);
    }

    public String toString(){
        return (getCharLabel(from.getX()+1) + (from.getX()+1) + " to " + getCharLabel(to.getX()+1) + (to.getY()+1)); 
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
