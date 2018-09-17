package justAnotherChessGame.view;


import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import justAnotherChessGame.controller.PieceImgController;
import justAnotherChessGame.model.Main;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.util.ImageGenerator;

public class BoxView extends Button {
	private Piece piece;
	private int x;
	private int y;
	private ImageView img = null;
	private static double size = Main.getStageHeight() > Main.getStageWidth() ? Main.getStageWidth() * 0.5 / 8 : Main.getStageWidth() * 0.5 / 8;
	
	public BoxView(final boolean color, final int x, final int y){
        super();
        this.x = x;
        this.y = y;
        this.piece = null;
        this.setStyle("-fx-background-radius: 0em;");
        this.setPrefSize(size, size);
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
            img = ImageGenerator.generateImage(PieceImgController.getImage(piece));
            img.setFitWidth(Main.getStageWidth() * 0.3 / 10);
            img.setFitHeight(Main.getStageWidth() * 0.3 / 10);
            img.setPreserveRatio(true);
            this.setGraphic(img);
            this.piece.setX(x);
            this.piece.setY(y);
        }
        else {
            img = new ImageView();
            this.setGraphic(img);
        }
    }
    
    public  void resize() {
        size = Main.getStageHeight() > Main.getStageWidth() ? Main.getStageWidth() * 0.5 / 8 : Main.getStageWidth() * 0.5 / 8;
        if(img != null) {
            img.setFitWidth(Main.getStageWidth() * 0.3 / 10);
            img.setFitHeight(Main.getStageWidth() * 0.3 / 10);
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
    
    
}
