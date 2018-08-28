package justAnotherChessGame.view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.SplitPane;
import javafx.scene.control.cell.TextFieldListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.controller.ScreenController;
import justAnotherChessGame.model.ChessBoard;
import justAnotherChessGame.model.Game;
import justAnotherChessGame.util.AudioPlayer;

public class GameView {
    
    private static final String FORMAT = ".png";
    private static final String RESFOLDER ="res/img/";
    
    public static void creategameView(final ChessBoard chessboard,  final ListView<String> lista,  final ListView<String> lista2,  final ListView<String> lista3) {
        AudioPlayer.createPlayer("GameAudio");
        AudioPlayer.setVolume(0.1);
        AudioPlayer.startPlayer();
        final BorderPane chess = new BorderPane();
        //chess.setStyle("-fx-background-color: brown;");       
        //center of the view: the chessboard
        final StackPane center = new StackPane(chessboard);
        center.setPrefSize(768, 768);
        chess.setCenter(center);
        chess.setMaxHeight(768);
        chess.setMaxWidth(1024);
        //split pane to create 2 containers on the left
        final SplitPane sp = new SplitPane();
        sp.setPrefSize(256, 768);       
        //listviews creation. They will be the left panel       
        //creating the three containers that will be add in the left paragraph
        lista.getItems().add("Elemento aggiunto successivamente");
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
                    try(InputStream is = Files.newInputStream(Paths.get(GameView.RESFOLDER + item + GameView.FORMAT))){
                        img = new Image(is);                
                    } catch(IOException e) {
                        System.out.println("Couldn't load image" + Paths.get(GameView.RESFOLDER + item + GameView.FORMAT));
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
                    try(InputStream is = Files.newInputStream(Paths.get(GameView.RESFOLDER + item + GameView.FORMAT))){
                        img = new Image(is);                
                    } catch(IOException e) {
                        System.out.println("Couldn't load image" + Paths.get(GameView.RESFOLDER + item + GameView.FORMAT));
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
        try(InputStream is = Files.newInputStream(Paths.get(GameView.RESFOLDER + "wood.jpg"))){
            img = new Image(is);                
        } catch(IOException e) {
            System.out.println("Couldn't load image"+ Paths.get(GameView.RESFOLDER + "wood.png"));
        }        
        lista.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        lista2.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        lista3.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        
        final StackPane s1 = new StackPane(lista2);
        final StackPane s2 = new StackPane(lista);
        final StackPane s3 = new StackPane(lista3);
        //set the height and width of the left containers
        s1.maxHeightProperty().bind(sp.widthProperty().multiply(0.53));
        s1.minHeightProperty().bind(sp.widthProperty().multiply(0.53));
        s3.minHeightProperty().bind(sp.widthProperty().multiply(0.53));
        s3.maxHeightProperty().bind(sp.widthProperty().multiply(0.53));
        chess.setLeft(sp);
        sp.getItems().addAll(s1, s2, s3);
        sp.setDividerPositions(0.3f, 0.6f, 0.9f);
        sp.setOrientation(Orientation.VERTICAL);
        //adding the scene to the controller and switching to it
        ScreenController.getIstance(new Scene(new BorderPane())).addScreen("ChessBoard", chess );
        ScreenController.getIstance(new Scene(new BorderPane())).activate("ChessBoard");
        
    }
    
    public static BorderPane createLogView() {
        final BorderPane chess = new BorderPane();
        //center of the view: the chessboard
        final ChessBoard chessboard = new ChessBoard(true);
        final StackPane center = new StackPane(chessboard);
        chessboard.loadPositions(Game.getIstance().saveChessboardState());
        chess.setCenter(GameView.createLabel());
       chess.setCenter(center);
        chess.setMaxHeight(768);
        chess.setMaxWidth(768);
        chess.getChildren().add(GameView.createLabel());
        return chess;
    }
    
    private static HBox createLabel() {
        final HBox result = new HBox();
        result.setPrefSize(200, 200);
        result.setAlignment(Pos.CENTER);
        Label label = null;        
        for(int i = 0; i > 8; i++) {
            label = new Label(Integer.toString(i));
            label.setPrefSize(20, 20);
            result.getChildren().add(label);
        }
        return result;
    }
}
