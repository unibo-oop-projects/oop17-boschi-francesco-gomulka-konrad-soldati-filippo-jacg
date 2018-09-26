package justAnotherChessGame.view.game;


import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import justAnotherChessGame.model.Main;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.util.ImageGenerator;
import justAnotherChessGame.util.PieceImageGenerator;
import justAnotherChessGame.util.Point;
import justAnotherChessGame.view.ResizableGraphicComponent;

/**
 * Class used to draw and manage every box of the chessboard.
 */
public class BoxViewImpl extends Button implements BoxView, ResizableGraphicComponent {
    
    private Piece piece;
    private int x;
    private int y;
    private ImageView img = null;
    private static double size = Math.min(Main.getStageHeight(), Main.getStageWidth() * 0.5);

    /**
     * Class constructor.
     * @param color is the color of the box: dark or light.
     * @param x is the first coordinate of the box.
     * @param y is the second coordinate of the box.
     */
    public BoxViewImpl(final boolean color, final int x, final int y){
        super();
        this.x = x;
        this.y = y;
        this.piece = null;
        this.setStyle("-fx-background-radius: 0em;");
        this.setPrefSize(size / 16, size / 16);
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
            img = ImageGenerator.generateImage(PieceImageGenerator.getImage(piece));
            img.setPreserveRatio(true);
            this.setGraphic(img);
            this.piece.setPoint(new Point(x, y));
        }
        else {
            img = new ImageView();
            this.setGraphic(img);
        }
        resize();
    }

    public void resize() {
        size = Math.min(Main.getStageHeight(), Main.getStageWidth() * 0.5);
        if(img != null) {
            img.setFitWidth(size * 0.5 / 10);
            img.setFitHeight(size * 0.5 / 10);
        }
        double siz = Math.min(Main.getStageWidth() * GameViewImpl.CHESSBOARD_PROPORTION , Main.getStageHeight()) / GameViewImpl.ROW_LENGTH;
        this.setPrefSize(siz, siz);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
