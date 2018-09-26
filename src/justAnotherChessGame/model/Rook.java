package justAnotherChessGame.model;

/**
 * Class relative to a Rook Piece.
 */
public class Rook extends Piece
{
    /**
     * Constructor of the Rook, same as piece.
     */
    public Rook(final boolean color, final int x, final int y){
        super(color,x,y);
    }

    protected Moves[] getMoves(){
        final Moves[] m =
            {
                    Moves.UP,
                    Moves.DOWN,
                    Moves.LEFT,
                    Moves.RIGHT
            };
        return m;
    }

    protected boolean usesSingleMove(){
        return false;
    }

    public String getName(){
        return "Rook";
    }
}