package justanotherchessgame.model;

/**
 * Class relative to a King Piece.
 */
public class King extends Piece {
    /**
     * Constructor of the king, same as piece.
     */
    public King(final boolean color, final int x, final int y) {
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
        return true;
    }

    public final String getName() {
        return "King";
    }
}