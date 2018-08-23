package justAnotherChessGame.model;

public class King extends Piece
{
    public King(boolean color, int x, int y)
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
        		Moves.RIGHT,
        		Moves.UP_LEFT,
        		Moves.UP_RIGHT,
        		Moves.DOWN_LEFT,
        		Moves.DOWN_RIGHT
            };
        return m;
    }

    protected boolean usesSingleMove(){return true;}
    public String getName(){return "King";}
}