package justAnotherChessGame.model;

import javafx.scene.image.Image;
import justAnotherChessGame.model.Moves;

public abstract class Piece
{
    protected boolean Moved;
    protected boolean color;

    // validMoves

    public Piece(boolean color)
    {
        this.color = color;
        //initializing variables to false
        Moved = false;

    }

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

    //protected abstract Moves[] getMoves();
    protected abstract boolean usesSingleMove();
    public abstract String getName();
}