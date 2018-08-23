package justAnotherChessGame.model;

public class Bishop extends Piece
{
    public Bishop(boolean color, int x, int y)
    {
        super(color,x,y);
    }

    protected Moves[] getMoves()
    {
    	Moves[] m =
            {
        		Moves.UP_RIGHT,
        		Moves.DOWN_RIGHT,
        		Moves.UP_LEFT,
        		Moves.DOWN_LEFT
            };
        return m;
    }

    protected boolean usesSingleMove(){return false;}
    public String getName(){return "Bishop";}
}