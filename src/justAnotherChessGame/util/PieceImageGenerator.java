package justAnotherChessGame.util;

import justAnotherChessGame.model.Piece;

/**
 * Class used to manage the path of the piece images.
 */
public class PieceImageGenerator {
    
    /**
     * Function used to generate the path of the image of a piece.
     * @param piece: The piece we want to generate the image.
     * @return: Return the image path.
     */
    public static String getImage(final Piece piece) {
        final String filename = piece.getColor() + "_" + piece.getName() + ".png";
        return filename;
    }

    /**
     * Function used to generate the path of the small image of a piece.
     * @param piece: The piece we want to generate the image.
     * @return: Return the image path.
     */
    public static String getTinyImage(final Piece piece) {
        final String filename = piece.getColor() + "_t" + piece.getName() + ".png";
        return filename;
    }
}
