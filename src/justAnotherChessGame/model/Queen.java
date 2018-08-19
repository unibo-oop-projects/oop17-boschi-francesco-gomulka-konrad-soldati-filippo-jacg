package justAnotherChessGame.model;

public class Queen extends Piece
{
    public Queen(boolean color)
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
        		Moves.RIGHT,
        		Moves.UP_LEFT,
        		Moves.UP_RIGHT,
        		Moves.DOWN_LEFT,
        		Moves.DOWN_RIGHT
            };
        return m;
    }

    protected boolean usesSingleMove(){return false;}
    protected String getName(){return "Queen";}
}