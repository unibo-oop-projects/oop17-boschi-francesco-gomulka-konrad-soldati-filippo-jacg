package justAnotherChessGame.view;


import java.io.File;
import java.util.Arrays;
import java.util.Optional;

import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.util.Pair;
import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.controller.ScreenController;
import justAnotherChessGame.model.Game;
import justAnotherChessGame.model.Main;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.util.AudioPlayer;
import justAnotherChessGame.util.ImageGenerator;

public class GameView {
    
    private static TakenListView lists = new TakenListView();
    
    public static void creategameView(final ChessboardView chessboard) {
        AudioPlayer.createPlayer("GameAudio");
        AudioPlayer.setVolume(0.1);
        AudioPlayer.startPlayer();      
        final BorderPane chess = new BorderPane();
        //center of the view: the chessboard
        final StackPane center = new StackPane(chessboard);
        center.setPrefSize(738, 738);
        chess.setCenter(center);
        chess.setMaxHeight(768);
        chess.setMaxWidth(1024);
        center.getChildren().add(createBorders(true));
        //split pane to create 2 containers on the left
        final SplitPane sp = new SplitPane();
        sp.setPrefSize(256, 768);
        StackPane right = new StackPane(createBorders(false));
        right.setPrefSize(30, 768);
        right.setStyle("-fx-background-color: rgb(153, 102, 0)");
        chess.setRight(right);
        //listviews creation. They will be the left panel               
        final StackPane s1 = new StackPane(lists.getLista2());
        final StackPane s2 = new StackPane(lists.getLista());
        final StackPane s3 = new StackPane(lists.getLista3());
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
        chess.getScene().getWindow().addEventFilter(WindowEvent.WINDOW_CLOSE_REQUEST, e->{
            e.consume();
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Program closing");
            alert.setHeaderText("You are closing the program.");
            alert.setContentText("Do you want to save the game state?");
            ButtonType buttonSave = new ButtonType("Save");
            ButtonType buttonNo = new ButtonType("Don't save");         
            alert.getButtonTypes().setAll(buttonSave, buttonNo);
            Optional<ButtonType> result = alert.showAndWait();
            if (result.get() == buttonSave){
                //TODO: MAKE THE USER ABLE TO CHOSE THE SAVING FILE
                FileChooser fileChooser = new FileChooser();                
                //Set extension filter
                FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("xml files (*.xml)", "xml");
                fileChooser.getExtensionFilters().add(extFilter);                                              
                //Show save file dialog
                File file = fileChooser.showSaveDialog(Main.getStage());                                                
                if(file != null){
                    if(!file.getName().contains(".")){
                        file = new File(file.getAbsolutePath() + ".xml");
                    }
                    AudioPlayer.closePlayer();
                    BoardController.saveGame(file);
                }             
            }
            Platform.exit();
        });
    }
    
    public static void addTakenpiece(Piece p) {
        lists.addPiece(p);
    }
    
    public static void addLog(Piece p, Pair<Integer, Integer> start) {
        lists.addLog(p, start, new Pair<Integer, Integer>(p.getX(), p.getY()));
    }
    
    public static void createLogView() {
        final AnchorPane pane = new AnchorPane();
        pane.setPrefSize(768, 768);
        final Scene scene = new Scene(pane);
        final Stage stage = new Stage();
        ImageGenerator.IconGenerator(stage, "Icon.png");
        stage.setTitle("Review");    
        pane.getChildren().add(GameView.createLogChess());
        scene.getStylesheets().add("justAnotherChessGame/view/style.css");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();         
    }
    
    private static ListView<String> createBorders(boolean flag){
        ListView<String> border = new ListView<String>();
        border.setCellFactory(lv -> new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item);
            }
        });
        for(int i = 1 ; i < 9 ; i++) {
            if(!flag) {
                border.getItems().add(Integer.toString(9-i));
            } else {
                border.getItems().add(Character.toString((char) (i+64)));
            }
            
        }       
        if(flag) {
            border.setTranslateY(370);
            border.setPrefSize(768, 30);
            border.setMaxSize(768, 30);
        } else {
            border.setPrefSize(30, 738);
            border.setMaxSize(30, 738);
        }  
        border.getStyleClass().add(flag == true ? "oBorderList" : "vBorderList");
        border.setStyle("-fx-background-color: rgb(153, 102, 0)");
        border.setOrientation(flag == true ? Orientation.HORIZONTAL : Orientation.VERTICAL);
        return border;
    }
    
    
    private static BorderPane createLogChess() {
        final BorderPane chess = new BorderPane();
        //center of the view: the chessboard
        final ChessboardView chessboard = new ChessboardView(true);
        chessboard.disabelAllSpaces();
        final StackPane center = new StackPane(chessboard);
        //TODO:LOAD THE POSITION FROM THE CLICKED INDEX
        BoardController.loadPositions(Game.getIstance().saveChessboardState(), chessboard);
        chess.setCenter(center);
        chess.setMaxHeight(768);
        chess.setMaxWidth(768);
        return chess;
    }
    
}
