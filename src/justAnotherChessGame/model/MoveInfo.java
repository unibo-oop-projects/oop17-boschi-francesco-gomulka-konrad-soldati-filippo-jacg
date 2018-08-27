package justAnotherChessGame.model;

import java.io.Serializable;

public class MoveInfo implements Serializable
{
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private int oldX;
    private int newX;
    private int oldY;
    private int newY;

    public MoveInfo(final int oldX, final int oldY, final int newX, final int newY) {
        this.oldX = oldX;
        this.oldY = oldY;
        this.newX = newX;
        this.newY = newY;
    }

    public String toString(){
        return (getCharLabel(oldX+1) + (oldY+1) + " to " + getCharLabel(newX+1) + (newY+1)); 
    }

    public int getOldX(){
        return this.oldX;
    }
    
    public int getOldY(){
        return this.oldY;
    }
    
    public int getNewX(){
        return this.newX;
    }
    
    public int getNewY(){
        return this.newY;
    }

    public void setOldX(final int oldX){
        this.oldX = oldX;
    }
    
    public void setOldY(final int oldY){
        this.oldY = oldY;
    }
    
    public void setNewX(final int newX){
        this.newX = newX;
    }
    
    public void setNewY(final int newX){
        this.newY = newX;
    }

    public int getGapX(){
        return this.newX - this.oldX;
    }
    
    public int getGapY(){
        return this.newY - this.oldY;
    }

    // Convert x position into letter
    private String getCharLabel(final int i) {
        return i > 0 && i < 27 ? String.valueOf((char)(i + 64)) : null;
    }
}
