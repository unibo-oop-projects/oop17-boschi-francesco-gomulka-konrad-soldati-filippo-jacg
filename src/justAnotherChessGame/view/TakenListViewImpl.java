package justAnotherChessGame.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.scene.Cursor;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import justAnotherChessGame.controller.Controller;
import justAnotherChessGame.controller.PieceImgController;
import justAnotherChessGame.model.Main;
import justAnotherChessGame.model.MoveInfo;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.util.FileManagement;
import justAnotherChessGame.util.ImageGenerator;
import justAnotherChessGame.util.Point;

/**
 * Class used to create the lists used in the game view.
 */
public class TakenListViewImpl implements TakenListView {

    private static final String FORMAT = ".png";
    private static final double LIST_PIECE_PROP = 0.4;
    private ListView<listMove> logList;    
    private ListView<ChessPiece> whiteList;
    private ListView<ChessPiece> blackList;
    private ObservableList<ChessPiece>blackPieces;
    private ObservableList<ChessPiece>whitePieces;
    private ObservableList<listMove>logListComponents;

    /**
     * Class constructor.
     * @param controller: The controller of the list.
     */
    public TakenListViewImpl(Controller controller) {
        System.out.println("creating lists");
        logList = new ListView<listMove>(); 
        whiteList = new ListView<ChessPiece>();
        blackList = new ListView<ChessPiece>();
        blackPieces = FXCollections.observableArrayList();
        whitePieces = FXCollections.observableArrayList();   
        logListComponents = FXCollections.observableArrayList();
        initializeLists(controller);
    }

    /**
     * Function used to initialize all the lists.
     * @param controller: The controlle of the lists.
     */
    private void initializeLists(Controller controller) {
        
        //adding the css to the lists.
        logList.getStyleClass().add("transpList");
        whiteList.getStyleClass().add("transpList");
        blackList.getStyleClass().add("transpList");      
        //adding the pieces to black listview
        blackPieces.add(new ChessPiece("King", "black_tKing", 0));
        blackPieces.add(new ChessPiece("Queen", "black_tQueen", 0));
        blackPieces.add(new ChessPiece("Bishop", "black_tBishop", 0));
        blackPieces.add(new ChessPiece("Knight", "black_tKnight", 0));
        blackPieces.add(new ChessPiece("Rook", "black_tRook", 0));
        blackPieces.add(new ChessPiece("Pawn", "black_tPawn", 0));
        //adding the pieces to white listview
        whitePieces.add(new ChessPiece("King", "white_tKing", 0));
        whitePieces.add(new ChessPiece("Queen", "white_tQueen", 0));
        whitePieces.add(new ChessPiece("Bishop", "white_tBishop", 0));
        whitePieces.add(new ChessPiece("Knight", "white_tKnight", 0));
        whitePieces.add(new ChessPiece("Rook", "white_tRook", 0));
        whitePieces.add(new ChessPiece("Pawn", "white_tPawn", 0));
        //setting the orientation of the pieces litviews
        whiteList.setOrientation(Orientation.HORIZONTAL);    
        blackList.setOrientation(Orientation.HORIZONTAL);
        
        //SET UP THE LOG LIST
        logList.setCellFactory(listview -> new ListCell<listMove>() {
            @Override
            protected void updateItem(listMove move, boolean empty) {
                super.updateItem(move, empty);
                if (empty) {
                    setGraphic(null);
                    setText(null);
                } else {
                    ImageView img = ImageGenerator.generateImage(PieceImgController.getTinyImage(move.getPiece()));
                    double dim = Math.min(Main.getStageHeight(), Main.getStageWidth()) * GameView.CHESSBOARD_PROPORTION / GameView.ROW_LENGTH;
                    img.setFitHeight(dim);
                    img.setFitWidth(dim);
                    img.setPreserveRatio(true);
                    String result = ":[" + Character.toString((char) (move.getStartPos().getX() + 65) ) + ";" + (move.getStartPos().getY() + 1) + "] ->" + "[" + Character.toString((char) (move.getFinalPos().getX() + 65) ) + ";" + (move.getFinalPos().getY() + 1) + "]";
                    setGraphic(img);
                    setText(result);
                }
            }
        });
        logList.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent event) {
                if(logList.getSelectionModel().getSelectedItem() != null) {
                    controller.logClicked(logList.getSelectionModel().getSelectedIndex());
                }
            }
        });
        //making the elements of the listview easier to click with the cursor switch
        logList.setOnMouseEntered(e->{
            logList.getScene().setCursor(Cursor.HAND);         
        });

        logList.setOnMouseReleased(e->{
            logList.getScene().setCursor(Cursor.DEFAULT);         
        });
        logList.setOnMouseExited(event -> {         
            if(logList.getScene() != null){
                logList.getScene().setCursor(Cursor.DEFAULT);
            }
        });      
        logList.setOnMousePressed(event -> {
            logList.getScene().setCursor(Cursor.HAND);                  
        });
        //binding the list to the listview
        logList.setItems(logListComponents);
        
        //SET UP THE WHITE LIST
        //setting the type of each cell to display the counter and the image of each piece
        whiteList.setCellFactory(listview -> new ListCell<ChessPiece>() {
            @Override
            protected void updateItem(ChessPiece piece, boolean empty) {
                ImageView imageView;
                super.updateItem(piece, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    imageView = ImageGenerator.generateImage(piece.getImage() + TakenListViewImpl.FORMAT);
                    double dim = Math.min(Main.getStageHeight(), Main.getStageWidth()) * TakenListViewImpl.LIST_PIECE_PROP / GameView.ROW_LENGTH;
                    imageView.setFitHeight(dim);
                    imageView.setFitWidth(dim);
                    imageView.setPreserveRatio(true);
                    setGraphic(imageView);
                    setText("x" + piece.getCount());
                }
            }
        });
        //binding the list to the listview
        whiteList.setItems(whitePieces);
        
        //SET UP THE BLACK LIST
        //setting the type of each cell to display the counter and the image of each piece
        blackList.setCellFactory(listview -> new ListCell<ChessPiece>() {
            @Override
            protected void updateItem(ChessPiece piece, boolean empty) {
                ImageView imageView = new ImageView();
                super.updateItem(piece, empty);
                if (empty) {
                    setGraphic(null);
                    setText(null);
                } else {
                    imageView = ImageGenerator.generateImage(piece.getImage() + TakenListViewImpl.FORMAT);
                    double dim = Math.min(Main.getStageHeight(), Main.getStageWidth()) * TakenListViewImpl.LIST_PIECE_PROP / GameView.ROW_LENGTH;
                    imageView.setFitHeight(dim);
                    imageView.setFitWidth(dim);
                    imageView.setPreserveRatio(true);
                    setGraphic(imageView);
                    setText("x" + piece.getCount());
                }
            }
        });
        //binding the list to the listview
        blackList.setItems(blackPieces);       
        //setting the background of the left pane by setting the background of each list
        Image img = ImageGenerator.generateImage("wood.jpg").getImage(); 
        logList.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        whiteList.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        blackList.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
    }

    public ListView<listMove> getLista() {
        return logList;
    }

    public ListView<ChessPiece> getLista2() {
        return whiteList;
    }

    public ListView<ChessPiece> getLista3() {
        return blackList;
    }


    public void addPiece(Piece p) {
        ChessPiece piece;
        if(!p.getColor().equals("white")) {
            piece = blackPieces.get(findInList(p));
        } else {
            piece = whitePieces.get(findInList(p));
        }
        piece.setCount(piece.getCount() + 1);
        whiteList.refresh();
        blackList.refresh();
    }

    public void addLog(Piece p, MoveInfo m) {
        logListComponents.add(0, new listMove(p, m));
        if(m.getPromotion() != null) {
            Piece newP = FileManagement.generatePiece(m.getPromotion().getSimpleName(), p.getColor().equals("white")? true : false, m.getTo().x, m.getTo().getY());
            logListComponents.add(0, new listMove(newP, m));
        }
        logList.refresh();
    }

    /**
     * Function used to find a piece inside the list
     * @param p
     * @return
     */
    private int findInList(Piece p) {
        int pos = 0;
        for(ChessPiece look : blackPieces) {
            if(look.getName().equals(p.getName())) {
                return pos;
            }
            pos++;
        }
        return -1;
    }
}


/**
 * This class is used inside the log list to represent each move in a easier way.
 */
class listMove{
    private final Piece piece;
    private final Point startPos;
    private final Point finalPos;

    /**
     * Class constructor.
     * @param p: The piece moved.
     * @param m: The move performed.
     */
    public listMove(Piece p, MoveInfo m) {
        piece = p;
        startPos = m.getFrom();
        finalPos = m.getTo();
    }

    public Piece getPiece() {
        return piece;
    }

    public Point getStartPos() {
        return startPos;
    }

    public Point getFinalPos() {
        return finalPos;
    }

}

/**
 * This class is used inside both taken piece lists to keep track of how many pieces of each type have been eaten.
 */
class ChessPiece{
    private final String name;
    private final String image;
    private int count;

    /**
     * Class constructor.
     * @param name: The piece name.
     * @param image: The name used to generate the image of the piece.
     * @param count: The counter incremented each type a piece of this type is eaten.
     */
    public ChessPiece(String name, String image, int count) {
        this.name = name;
        this.image = image;
        this.count = count;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
