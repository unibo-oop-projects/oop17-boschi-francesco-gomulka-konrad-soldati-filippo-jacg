package justAnotherChessGame.model;

public class King extends Piece
{
    public King(final boolean color, final int x, final int y){
        super(color,x,y);
    }

    protected Moves[] getMoves(){
        final Moves[] m =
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

    protected boolean usesSingleMove(){
        return true;
    }

    public String getName(){
        return "King";
    }
}