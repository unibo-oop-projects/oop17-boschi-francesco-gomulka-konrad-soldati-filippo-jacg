package justAnotherChessGame.controller;

import justAnotherChessGame.model.Piece;

public class PieceImgController {
	public static String getImage(Piece piece) {
	    String location = "res/img/";
            String filename = piece.getColor() + "_" + piece.getName() + ".png";
            return location+filename;
	}
	
	public static String getTinyImage(Piece piece) {
	    String location = "res/img/";
	    String filename = piece.getColor() + "_t" + piece.getName() + ".png";
            return location+filename;
	}
}
