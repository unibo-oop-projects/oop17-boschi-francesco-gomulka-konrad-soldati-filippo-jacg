package justAnotherChessGame.view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import justAnotherChessGame.controller.PieceImgController;
import justAnotherChessGame.model.Piece;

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
            try(InputStream is = Files.newInputStream(Paths.get(PieceImgController.getImage(piece)))){
                final ImageView img = new ImageView(new Image(is));            
                img.setFitHeight(75);
                img.setFitWidth(50);
                this.setGraphic(img);
            } catch(IOException e) {
                System.out.println("Couldn't load image" + Paths.get(PieceImgController.getImage(piece)) );
            }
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
