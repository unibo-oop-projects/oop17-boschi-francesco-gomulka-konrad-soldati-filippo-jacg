package justanotherchessgame.model;

/**
 * Class relative to a Queen Piece.
 */
public class Queen extends Piece {
    /**
     * Constructor of the Queen, same as piece.
     */
    public Queen(final boolean color, final int x, final int y) {
        super(color, x, y);
    }

    protected final Moves[] getMoves() {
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

    protected final boolean usesSingleMove() {
        return false;
    }

    public final String getName() {
        return "Queen";
    }
}