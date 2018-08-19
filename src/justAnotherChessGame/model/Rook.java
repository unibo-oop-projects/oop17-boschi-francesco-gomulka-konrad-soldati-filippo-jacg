package justAnotherChessGame.model;

public class Rook extends Piece
{
    public Rook(boolean color)
    {
        super(color);
    }

    protected Moves[] getMoves()
    {
    	Moves[] m =
            {
        		Moves.UP,
        		Moves.DOWN,
        		Moves.LEFT,
        		Moves.LEFT
            };
        return m;
    }

    protected boolean usesSingleMove(){return false;}
    protected String getName(){return "Rook";}
}