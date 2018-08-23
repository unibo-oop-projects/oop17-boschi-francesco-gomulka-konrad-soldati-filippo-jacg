package justAnotherChessGame.model;

public class Queen extends Piece
{
    public Queen(boolean color, int x, int y)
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

    protected boolean usesSingleMove(){return false;}
    public String getName(){return "Queen";}
}