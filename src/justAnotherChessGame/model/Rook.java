package justAnotherChessGame.model;

public class Rook extends Piece
{
    public Rook(boolean color, int x, int y)
    {
        super(color,x,y);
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
    public String getName(){return "Rook";}
}