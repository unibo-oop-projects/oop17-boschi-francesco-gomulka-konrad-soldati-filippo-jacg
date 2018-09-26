package justanotherchessgame.model;

/**
 * Class relative to a Bishop Piece.
 */
public class Bishop extends Piece {
    /**
     * Constructor of the bishop, same as piece.
     */
    public Bishop(final boolean color, final int x, final int y) {
        super(color, x, y);
    }

    protected final Moves[] getMoves() {
        final Moves[] m =
            {
                    Moves.UP_RIGHT,
                    Moves.DOWN_RIGHT,
                    Moves.UP_LEFT,
                    Moves.DOWN_LEFT
            };
        return m;
    }

    protected final boolean usesSingleMove() {
        return false;
    }

    public final String getName() {
        return "Bishop";
    }
}