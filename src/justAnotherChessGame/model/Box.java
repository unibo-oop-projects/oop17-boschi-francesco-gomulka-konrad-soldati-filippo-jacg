package justAnotherChessGame.model;

import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import justAnotherChessGame.controller.PieceImgController;

public class Box extends Button {
    private int x;
    private int y;
    private Piece piece;
    
    public Box(boolean color, int x, int y)
    {
        super();
        this.x = x;
        this.y = y;
        //this.piece = null;
        this.getStyleClass().add("chess-space");
        
        if (color)
            this.getStyleClass().add("whiteButton");
        else
            this.getStyleClass().add("blackButton");
    }
    
    public boolean hasPiece() {
        return this.piece!=null;
    }
    
    public Piece getPiece(){
        return this.piece;
    }
    
    public void drawPiece(Piece piece) {
        this.piece = piece;
        if (this.piece != null)
            this.setGraphic( new ImageView ( PieceImgController.getImage(piece)) );
        else
            this.setGraphic( new ImageView());
    }
    
    public void setX(int x) {
        this.x = x;
    }
    public int getX() {
        return this.x;
    }

    public void setY(int y) {
        this.y = y;
    }
    
    public int getY() {
        return this.y;
    }
}
