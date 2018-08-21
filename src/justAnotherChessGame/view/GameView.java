package justAnotherChessGame.view;


import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.geometry.Orientation;
import javafx.scene.Cursor;
import javafx.scene.control.ListView;
import javafx.scene.control.SplitPane;
import javafx.scene.control.cell.TextFieldListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import justAnotherChessGame.model.ChessBoard;

public class GameView {
    
    public static BorderPane creategameView(ChessBoard chessboard,  ListView<String> lista,  ListView<String> lista2,  ListView<String> lista3) {
        BorderPane chess = new BorderPane();
        //center of the view: the chessboard
        StackPane center = new StackPane(chessboard);
        chess.setCenter(center);
        chess.setMaxHeight(768);
        chess.setMaxWidth(1024);
        //split pane to create 2 containers on the left
        SplitPane sp = new SplitPane();
        sp.setPrefSize(256, 768);       
        //listviews creation. They will be the left panel       
        //creating the three containers that will be add in the left paragraph
        lista.getItems().add("Elemento aggiunto successivamente");
        lista.setCellFactory(TextFieldListCell.forListView());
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
        
        lista2.getItems().add("Elemento aggiunto successivamente");
        lista2.setCellFactory(TextFieldListCell.forListView());
        lista3.getItems().add("Elemento aggiunto successivamente");
        lista3.setCellFactory(TextFieldListCell.forListView());
        Image img = null;
        try(InputStream is = Files.newInputStream(Paths.get("res/wood.jpg"))){
            img = new Image(is);                
        } catch(IOException e) {
            System.out.println("Couldn't load image");
        }        
        lista.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        lista2.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        lista3.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        
        StackPane s1 = new StackPane(lista2);
        StackPane s2 = new StackPane(lista);
        StackPane s3 = new StackPane(lista3);
        //set the height and width of the left containers
        s1.maxHeightProperty().bind(sp.widthProperty().multiply(0.53));
        s1.minHeightProperty().bind(sp.widthProperty().multiply(0.53));
        s3.minHeightProperty().bind(sp.widthProperty().multiply(0.53));
        s3.maxHeightProperty().bind(sp.widthProperty().multiply(0.53));
        chess.setLeft(sp);
        sp.getItems().addAll(s1, s2, s3);
        sp.setDividerPositions(0.3f, 0.6f, 0.9f);
        sp.setOrientation(Orientation.VERTICAL);
        return chess;
        
    }
}
