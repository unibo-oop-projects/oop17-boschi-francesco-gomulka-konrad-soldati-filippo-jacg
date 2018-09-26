package justanotherchessgame.model;

/**
 * Class relative to a Knight Piece.
 */
public class Knight extends Piece {
    /**
     * Constructor of the king, same as piece.
     */
    public Knight(final boolean color, final int x, final int y) {
        super(color, x, y);
    }

    protected final Moves[] getMoves() {
        final Moves[] m =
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

    protected final boolean usesSingleMove() {
        return true;
    }

    public final String getName() {
        return "Knight";
    }
}