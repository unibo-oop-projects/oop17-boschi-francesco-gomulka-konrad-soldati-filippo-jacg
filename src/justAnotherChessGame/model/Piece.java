package justAnotherChessGame.model;

import javafx.scene.image.Image;
import justAnotherChessGame.model.Moves;

public abstract class Piece
{
    protected boolean Moved;
    protected boolean color;
    protected int x;
    protected int y;

    // validMoves

    public Piece(boolean color, int x, int y)
    {
        this.color = color;
        //initializing variables to false
        Moved = false;
        this.x = x;
        this.y = y;
    }

    public int getX(){ return x; }
	public void setX(int x){ this.x = x; }

	public int getY(){ return y; }
	public void setY(int y){ this.y = y; }
    
    public boolean getMoved()
    {
        return this.Moved;
    }

    public void setMoved(boolean firstmove)
    {
        this.Moved = firstmove;
    }


    // Get piece color as string
    public String getColor()
    {
        if (this.color)
            return "white";
        else
            return "black";
    }

    // returns true if color is white
    public boolean isWhite()
    {
        return this.color;
    }

    public String toString()
    {
        return (this.getName() + " " + this.getColor());
    }

    protected abstract Moves[] getMoves();
    protected abstract boolean usesSingleMove();
    public abstract String getName();
}