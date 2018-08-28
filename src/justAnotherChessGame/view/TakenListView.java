package justAnotherChessGame.view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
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
    private  ListView<String> lista2;
    private  ListView<String> lista3;
    
    public TakenListView() {
        lista = new ListView<String>(); 
        lista2 = new ListView<String>();
        lista3 = new ListView<String>();
        initializeLists();
    }
    
    private void initializeLists() {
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
        
        lista2.setCellFactory(listview -> new ListCell<String>() {
            private ImageView imageView = new ImageView();
            @Override
            public void updateItem(final String item, final boolean empty) {
                Image img = null;
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    try(InputStream is = Files.newInputStream(Paths.get(TakenListView.RESFOLDER + item + TakenListView.FORMAT))){
                        img = new Image(is);                
                    } catch(IOException e) {
                        System.out.println("Couldn't load image" + Paths.get(TakenListView.RESFOLDER + item + TakenListView.FORMAT));
                    }        
                    // true makes this load in background
                    // see other constructors if you want to control the size, etc 
                    imageView.setImage(img);
                    setGraphic(imageView);
                    setText("x0");
                }
            }
        });
        
        lista3.setCellFactory(listview -> new ListCell<String>() {
            private ImageView imageView = new ImageView();
            @Override
            public void updateItem(String item, boolean empty) {
                Image img = null;
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    try(InputStream is = Files.newInputStream(Paths.get(TakenListView.RESFOLDER + item + TakenListView.FORMAT))){
                        img = new Image(is);                
                    } catch(IOException e) {
                        System.out.println("Couldn't load image" + Paths.get(TakenListView.RESFOLDER + item + TakenListView.FORMAT));
                    }        
                    // true makes this load in background
                    // see other constructors if you want to control the size, etc 
                    imageView.setImage(img);
                    setGraphic(imageView);
                    setText("x0");
                }
            }
        });
               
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

    public ListView<String> getLista2() {
        return lista2;
    }

    public ListView<String> getLista3() {
        return lista3;
    }
    
    public void addPiece(Piece p, boolean color) {
        if(color) {
            lista3.getItems().add(PieceImgController.getTinyImage(p));
        } else {
            lista2.getItems().add(PieceImgController.getTinyImage(p));
        }
    }
}
