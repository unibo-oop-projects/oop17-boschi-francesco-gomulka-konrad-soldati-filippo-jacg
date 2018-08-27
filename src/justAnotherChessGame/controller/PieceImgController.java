package justAnotherChessGame.controller;

import justAnotherChessGame.model.Piece;

public class PieceImgController {
    
	public static String getImage(final Piece piece) {
	    final String location = "res/img/";
            final String filename = piece.getColor() + "_" + piece.getName() + ".png";
            return location+filename;
	}
	
	public static String getTinyImage(final Piece piece) {
	    final String location = "res/img/";
	    final String filename = piece.getColor() + "_t" + piece.getName() + ".png";
            return location+filename;
	}
}
