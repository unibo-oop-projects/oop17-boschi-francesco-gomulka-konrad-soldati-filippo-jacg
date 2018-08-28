package justAnotherChessGame.view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.scene.Cursor;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.cell.TextFieldListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.controller.PieceImgController;
import justAnotherChessGame.model.Piece;

public class TakenListView {
    
    private static final String FORMAT = ".png";
    private static final String RESFOLDER ="res/img/";
    
    //private final List<String> blackList = Arrays.asList("black_tKing", "black_tQueen", "black_tBishop", "black_tKnight", "black_tRook");
    //private final List<String> whiteList = Arrays.asList("white_tKing", "white_tQueen", "white_tBishop", "white_tKnight", "white_tRook");
    private  ListView<String> lista;    
    private  ListView<ChessPiece> lista2;
    private  ListView<ChessPiece> lista3;
    private ObservableList<ChessPiece>blackPieces;
    private ObservableList<ChessPiece>whitePieces;
    
    public TakenListView() {
        lista = new ListView<String>(); 
        lista2 = new ListView<ChessPiece>();
        lista3 = new ListView<ChessPiece>();
        blackPieces = FXCollections.observableArrayList();
        whitePieces = FXCollections.observableArrayList();        
        initializeLists();
    }
    
    private void initializeLists() {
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
        lista2.setOrientation(Orientation.HORIZONTAL);    
        lista3.setOrientation(Orientation.HORIZONTAL);
        lista.setCellFactory(TextFieldListCell.forListView());
        
        lista.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(final MouseEvent event) {
                System.out.println("clicked on " + lista.getSelectionModel().getSelectedItem());
                if(lista.getSelectionModel().getSelectedItem() != null) {
                    BoardController.logClicked(lista.getSelectionModel().getSelectedIndex());
                }
            }
        });
        //making the elements of the listview easier to click with the cursor switch
        lista.setOnMouseEntered(e->{
            lista.getScene().setCursor(Cursor.HAND);         
        });
        
        lista.setOnMouseReleased(e->{
            lista.getScene().setCursor(Cursor.DEFAULT);         
        });
        lista.setOnMouseExited(event -> {         
                if(lista.getScene() != null){
                    lista.getScene().setCursor(Cursor.DEFAULT);
                }
        });      
        lista.setOnMousePressed(event -> {
            lista.getScene().setCursor(Cursor.HAND);                  
        });
       
        //setting the type of each cell to display the counter and the image of each piece
        lista2.setCellFactory(listview -> new ListCell<ChessPiece>() {
            @Override
            protected void updateItem(ChessPiece piece, boolean empty) {
                ImageView imageView = new ImageView();
                super.updateItem(piece, empty);
                Image img = null;
                if (empty) {
                    setGraphic(null);
                } else {
                    try(InputStream is = Files.newInputStream(Paths.get(TakenListView.RESFOLDER + piece.getImage() + TakenListView.FORMAT))){
                        img = new Image(is);                
                    } catch(IOException e) {
                        System.out.println("Couldn't load image" + Paths.get(TakenListView.RESFOLDER + piece.getImage() + TakenListView.FORMAT));
                    }        
                    imageView.setImage(img);
                    setGraphic(imageView);
                    setText("x" + piece.getCount());
                }
            }
        });
        //binding the list to the listview
        lista2.setItems(blackPieces);
        
        //setting the type of each cell to display the counter and the image of each piece
        lista3.setCellFactory(listview -> new ListCell<ChessPiece>() {
            @Override
            protected void updateItem(ChessPiece piece, boolean empty) {
                ImageView imageView = new ImageView();
                super.updateItem(piece, empty);
                Image img = null;
                if (empty) {
                    setGraphic(null);
                } else {
                    try(InputStream is = Files.newInputStream(Paths.get(TakenListView.RESFOLDER + piece.getImage() + TakenListView.FORMAT))){
                        img = new Image(is);                
                    } catch(IOException e) {
                        System.out.println("Couldn't load image" + Paths.get(TakenListView.RESFOLDER + piece.getImage() + TakenListView.FORMAT));
                    }        
                    imageView.setImage(img);
                    setGraphic(imageView);
                    setText("x" + piece.getCount());
                }
            }
        });
        //binding the list to the listview
        lista3.setItems(whitePieces);       
        //setting the background of the left pane by setting the background of each list
        Image img = null;
        try(InputStream is = Files.newInputStream(Paths.get(TakenListView.RESFOLDER + "wood.jpg"))){
            img = new Image(is);                
        } catch(IOException e) {
            System.out.println("Couldn't load image"+ Paths.get(TakenListView.RESFOLDER + "wood.png"));
        }        
        lista.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        lista2.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        lista3.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
    }

    public ListView<String> getLista() {
        return lista;
    }

    public ListView<ChessPiece> getLista2() {
        return lista2;
    }

    public ListView<ChessPiece> getLista3() {
        return lista3;
    }
    
    public void addPiece(Piece p) {
        ChessPiece piece;
        if(p.getColor().equals("white")) {
            piece = blackPieces.get(findInList(p));
        } else {
            piece = whitePieces.get(findInList(p));
        }
        piece.setCount(piece.getCount() + 1);
        lista2.refresh();
        lista3.refresh();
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
