package justAnotherChessGame.model;

import javafx.scene.image.Image;
import justAnotherChessGame.model.Moves;

public abstract class Piece
{
    protected boolean Moved;
    protected Image image;
    protected boolean color;

    // validMoves

    public Piece(boolean color)
    {
        this.color = color;

        //initializing variables to false
        Moved = false;

        String location = "res/pieces/";
        String filename = this.getColor() + "_" + this.getName() + ".png";
        this.image = new Image(location + filename);

    }

    public boolean getMoved()
    {
        return this.Moved;
    }

    public void setMoved(boolean firstmove)
    {
        this.Moved = firstmove;
    }

    // Returns image of chess piece
    public Image getImage()
    {
        return this.image;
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
    protected abstract String getName();
}