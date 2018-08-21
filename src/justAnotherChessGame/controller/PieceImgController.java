package justAnotherChessGame.controller;

import justAnotherChessGame.model.Piece;

public class PieceImgController {
	public static String getImage(Piece piece) {
		String location = "res/pieces/";
        String filename = piece.getColor() + "_" + piece.getName() + ".png";
        return location+filename;
	}
}
