package justAnotherChessGame.view;


import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import justAnotherChessGame.controller.PieceImgController;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.util.ImageGenerator;

public class BoxView extends Button {
	private Piece piece;
	private int x;
	private int y;
	
	public BoxView(final boolean color, final int x, final int y){
        super();
        this.x = x;
        this.y = y;
        this.piece = null;
        this.getStyleClass().add("chess-space");       
        if (color) {
            this.getStyleClass().add("whiteButton");
        }
        else {
            this.getStyleClass().add("blackButton");
        }   
    }
		
    public boolean hasPiece() {
        return this.piece!=null;
    }
    
    public Piece getPiece(){
        return this.piece;
    }
    
    public void reachableBox() {
        this.getStyleClass().add("reachableSpace");
    }
    
    public void notReachableBox() {
        this.getStyleClass().remove("reachableSpace");
    }
    
    public void selectBox() {
        this.getStyleClass().add("selectedSpace");
    }
    
    public void deselectBox() {
        this.getStyleClass().remove("selectedSpace");
    }
    
    public void drawPiece(final Piece piece) {
        this.piece = piece;
        if (this.piece != null) {
            ImageView img = ImageGenerator.generateImage(PieceImgController.getImage(piece));
            img.setFitHeight(75);
            img.setFitWidth(50);
            this.setGraphic(img);
            this.piece.setX(x);
            this.piece.setY(y);
        }
        else {
            this.setGraphic( new ImageView());
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
    
    
}
