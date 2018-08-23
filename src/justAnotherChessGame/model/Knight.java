package justAnotherChessGame.model;

public class Knight extends Piece
{
    public Knight(boolean color, int x, int y)
    {
        super(color,x,y);
    }

    protected Moves[] getMoves()
    {
    	Moves[] m =
            {
            	Moves.KNIGHT_UPL,
            	Moves.KNIGHT_UPR,
            	Moves.KNIGHT_LEFTU,
            	Moves.KNIGHT_LEFTD,
            	Moves.KNIGHT_RIGHTU,
            	Moves.KNIGHT_RIGHTD,
            	Moves.KNIGHT_DOWNL,
            	Moves.KNIGHT_DOWNR
            };
        return m;
    }

    protected boolean usesSingleMove(){return true;}
    public String getName(){return "Knight";}
}