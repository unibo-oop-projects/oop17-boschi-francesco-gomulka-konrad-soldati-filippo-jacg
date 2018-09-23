package justAnotherChessGame.util;

import javafx.application.Platform;
import justAnotherChessGame.model.Bishop;
import justAnotherChessGame.model.King;
import justAnotherChessGame.model.Knight;
import justAnotherChessGame.model.Pawn;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.model.Queen;
import justAnotherChessGame.model.Rook;

/**
 * utility class used to generate pieces and classes from strings.
 */
public class PieceUtility {
    
    /**
     * Function used to generate a piece from its information.
     * @param name: The piece name.
     * @param color: The piece color:
     * @param x: The first coordinate of the piece.
     * @param y: The second coordinate of the piece.
     * @return: Return the piece created.
     */
    public static Piece generatePiece(final String name, final boolean color, final int x, final int y) {
        Piece result = null;
        switch(name) {
        case "King":{
            result = new King(color, x, y);
            break;  
        } 
        case "Queen":{
            result = new Queen(color, x, y);
            break;  
        } 
        case "Bishop":{
            result = new Bishop(color, x, y);
            break;  
        } 
        case "Knight":{
            result = new Knight(color, x, y);
            break;  
        } 
        case "Rook":{
            result = new Rook(color, x, y);
            break;  
        } 
        case "Pawn":{
            result = new Pawn(color, x, y);
            break;  
        }
        default:{
            Platform.exit();
        }
        }
        return result;    
    }

    /**
     * Function used to generate a class used to keep track of the pieces promoted.
     * @param name: The piece name.
     * @return: Return the class created.
     */
    public static Class<? extends Piece> generateClass(final String name) {
        Class<? extends Piece> result = null;
        switch(name) {
        case "King":{
            result = King.class;
            break;  
        } 
        case "Queen":{
            result = Queen.class;
            break;  
        } 
        case "Bishop":{
            result = Bishop.class;
            break;  
        } 
        case "Knight":{
            result = Knight.class;
            break;  
        } 
        case "Rook":{
            result = Rook.class;
            break;  
        } 
        case "Pawn":{
            result = Pawn.class;
            break;  
        }
        default:{
            Platform.exit();
        }
        }
        return result;    
    }

}
