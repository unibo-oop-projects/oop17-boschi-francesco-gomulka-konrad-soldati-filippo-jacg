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
import javafx.util.Pair;
import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.controller.PieceImgController;
import justAnotherChessGame.model.Main;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.util.ImageGenerator;

public class TakenListView {
    
    private static final String FORMAT = ".png";
    
    //private final List<String> blackList = Arrays.asList("black_tKing", "black_tQueen", "black_tBishop", "black_tKnight", "black_tRook");
    //private final List<String> whiteList = Arrays.asList("white_tKing", "white_tQueen", "white_tBishop", "white_tKnight", "white_tRook");
    private  ListView<listMove> logList;    
    private  ListView<ChessPiece> whiteList;
    private  ListView<ChessPiece> blackList;
    private ObservableList<ChessPiece>blackPieces;
    private ObservableList<ChessPiece>whitePieces;
    private ObservableList<listMove>logListComponents;
    
    public TakenListView() {
        logList = new ListView<listMove>(); 
        whiteList = new ListView<ChessPiece>();
        blackList = new ListView<ChessPiece>();
        blackPieces = FXCollections.observableArrayList();
        whitePieces = FXCollections.observableArrayList();   
        logListComponents = FXCollections.observableArrayList();
        initializeLists();
    }
    
    private void initializeLists() {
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
        logList.setCellFactory(listview -> new ListCell<listMove>() {
            @Override
            protected void updateItem(listMove move, boolean empty) {
                super.updateItem(move, empty);
                if (empty) {
                    setGraphic(null);
                    setText(null);
                } else {
                    ImageView img = ImageGenerator.generateImage(PieceImgController.getTinyImage(move.getPiece()));
                    img.setFitHeight(Main.getStageHeight() > Main.getStageWidth() ? Main.getStageWidth() * 0.4 / 8 : Main.getStageWidth() * 0.4 / 8);
                    img.setFitWidth(Main.getStageHeight() > Main.getStageWidth() ? Main.getStageWidth() * 0.4 / 8 : Main.getStageWidth() * 0.4 / 8);
                    img.setPreserveRatio(true);
                    String result = ":[" + Character.toString((char) (move.getStartPos().getKey() + 65) ) + ";" + (move.getStartPos().getValue() + 1) + "] ->" + "[" + Character.toString((char) (move.getFinalPos().getKey() + 65) ) + ";" + (move.getFinalPos().getValue() + 1) + "]";
                    setGraphic(img);
                    setText(result);
                }
            }
        });
       
        
        logList.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent event) {
                System.out.println("clicked on " + logList.getSelectionModel().getSelectedItem());
                if(logList.getSelectionModel().getSelectedItem() != null) {
                    BoardController.logClicked(logList.getSelectionModel().getSelectedIndex());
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
        //setting the type of each cell to display the counter and the image of each piece
        whiteList.setCellFactory(listview -> new ListCell<ChessPiece>() {
            @Override
            protected void updateItem(ChessPiece piece, boolean empty) {
                ImageView imageView;
                super.updateItem(piece, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    imageView = ImageGenerator.generateImage(piece.getImage() + TakenListView.FORMAT);
                    imageView.setFitHeight(Main.getStageHeight() > Main.getStageWidth() ? Main.getStageWidth() * 0.4 / 8 : Main.getStageWidth() * 0.4 / 8);
                    imageView.setFitWidth(Main.getStageHeight() > Main.getStageWidth() ? Main.getStageWidth() * 0.4 / 8 : Main.getStageWidth() * 0.4 / 8);
                    imageView.setPreserveRatio(true);
                    setGraphic(imageView);
                    setText("x" + piece.getCount());
                }
            }
        });
        //binding the list to the listview
        whiteList.setItems(whitePieces);
        
        //setting the type of each cell to display the counter and the image of each piece
        blackList.setCellFactory(listview -> new ListCell<ChessPiece>() {
            @Override
            protected void updateItem(ChessPiece piece, boolean empty) {
                ImageView imageView = new ImageView();
                super.updateItem(piece, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    imageView = ImageGenerator.generateImage(piece.getImage() + TakenListView.FORMAT);
                    imageView.setFitHeight(Main.getStageHeight() > Main.getStageWidth() ? Main.getStageWidth() * 0.4 / 8 : Main.getStageWidth() * 0.4 / 8);
                    imageView.setFitWidth(Main.getStageHeight() > Main.getStageWidth() ? Main.getStageWidth() * 0.4 / 8 : Main.getStageWidth() * 0.4 / 8);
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
        logList.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        whiteList.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        blackList.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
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
        if(p.getColor().equals("white")) {
            piece = blackPieces.get(findInList(p));
        } else {
            piece = whitePieces.get(findInList(p));
        }
        piece.setCount(piece.getCount() + 1);
        whiteList.refresh();
        blackList.refresh();
    }
    
    public void addLog(Piece p, Pair<Integer,Integer>start, Pair<Integer,Integer>end) {
        logListComponents.add(new listMove(p, start, end));
        System.out.println(logListComponents.size());
        logList.refresh();
    }
    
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



class listMove{
    private final Piece piece;
    private final Pair<Integer, Integer> startPos;
    private final Pair<Integer, Integer> finalPos;
    
    public listMove(Piece p, Pair<Integer, Integer> start, Pair<Integer, Integer> end ) {
        piece = p;
        startPos = start;
        finalPos = end;
    }
    
    public Piece getPiece() {
        return piece;
    }
    
    public Pair<Integer, Integer> getStartPos() {
        return startPos;
    }
    
    public Pair<Integer, Integer> getFinalPos() {
        return finalPos;
    }
}

class ChessPiece{
    private final String name;
    private final String image;
    private int count;

    public ChessPiece(String name, String image, int count) {
        this.name = name;
        this.image = image;
        this.count = count;

        // Resize the image, if necessary
        //this.image.setFitHeight(25);
        //this.image.setFitWidth(20);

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
