package justAnotherChessGame.view;


import java.io.File;
import java.util.Optional;
import javafx.application.Platform;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaPlayer.Status;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.util.Duration;
import javafx.util.Pair;
import justAnotherChessGame.controller.Controller;
import justAnotherChessGame.controller.ScreenController;
import justAnotherChessGame.model.Main;
import justAnotherChessGame.model.MoveInfo;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.util.ImageGenerator;

public class GameView {
    
    //Constants
    public static final double CHESSBOARD_PROPORTION = 0.5;
    public static final double MARGIN_PROPORTION = 0.25;
    public static final int ROW_LENGTH = 8;
   //Vars
    private static double stageHeight = Main.getStageHeight();
    private static double stageWidth = Main.getStageWidth();    
    //All graphichs component needed to resize the view
    private static MenuContainer menu;
    private static MenuLine save;
    private static MenuLine sound;
    private static MenuLine back;
    private static TakenListView lists;
    //Taken list view was changed so to be initialized everytime a controller is set
    private static SplitPane leftPane = null;
    private static SplitPane right = null;
    private static BorderPane chess = null;
    private static ChessboardView Chessboard = null;
    private static StackPane center = null;   
    private static MediaPlayer player;
    
    //Controller
    //TODO: Make non static
    private static Controller controller;
    public static void setController(Controller controller) {
        System.out.println("sett controller");
    	GameView.controller = controller;
    	lists = new TakenListView(controller);
    }

    
    public static void creategameView(final ChessboardView chessboard, final Controller controller) {
        setController(controller);
    	Chessboard = chessboard;
    	//TODO: ...
    	lists = new TakenListView(controller);
    	//creating audioplayer
        final String musicFile = "res/audio/GameAudio.wav";
        final Media song = new Media(new File(musicFile).toURI().toString());        
        player = new MediaPlayer(song);
        player.play();
        player.setOnEndOfMedia(new Runnable() {
            public void run() {
                player.seek(Duration.ZERO);
            }
        });      
        //creating the main container        
        chess = new BorderPane();
        chess.setStyle("-fx-background-color: blue;");
        chess.setPrefSize(stageWidth, stageHeight);       
        //CENTER OF THE VIEW      
        center = new StackPane(chessboard);
        chessboard.setAlignment(Pos.CENTER);
        chess.setCenter(center);       
        //LEFT COLUMN OF THE VIEW
        leftPane = new SplitPane();
        leftPane.setMinSize(100, 100);
        //listviews creation. They will be the left panel               
        final StackPane s1 = new StackPane(lists.getLista2());
        final StackPane s2 = new StackPane(lists.getLista());
        final StackPane s3 = new StackPane(lists.getLista3());
        //set the height and width of the left containers
        s1.maxHeightProperty().bind(leftPane.widthProperty().multiply(0.53));
        s1.minHeightProperty().bind(leftPane.widthProperty().multiply(0.53));
        s3.minHeightProperty().bind(leftPane.widthProperty().multiply(0.53));
        s3.maxHeightProperty().bind(leftPane.widthProperty().multiply(0.53));
        leftPane.getItems().addAll(s1, s2, s3);
        leftPane.setDividerPositions(0.3f, 0.6f, 0.9f);
        leftPane.setOrientation(Orientation.VERTICAL);
        chess.setLeft(leftPane);      
        //RIGHT COLUMN OF THE VIEW
        right = new SplitPane();
        right.setMinSize(100, 100);
        final StackPane s4 = new StackPane();
        final StackPane s5 = new StackPane(new ListView<String>());
        final StackPane s6 = new StackPane();
        //set the height and width of the left containers
        s4.maxHeightProperty().bind(right.widthProperty().multiply(0.53));
        s4.minHeightProperty().bind(right.widthProperty().multiply(0.53));
        s6.minHeightProperty().bind(right.widthProperty().multiply(0.53));
        s6.maxHeightProperty().bind(right.widthProperty().multiply(0.53));
        right.getItems().addAll(s4, s5, s6);
        right.setDividerPositions(0.3f, 0.6f, 0.9f);
        right.setOrientation(Orientation.VERTICAL);
        chess.setRight(right);
       
        //timers
        //TODO: MAKE TIMERS WORKING WITH MODEL TIME
        TimerView t1 = new TimerView(true, 0);
        t1.maxHeightProperty().bind(right.widthProperty().multiply(0.53));
        t1.minHeightProperty().bind(right.widthProperty().multiply(0.53));
        t1.maxWidthProperty().bind(right.widthProperty());
        t1.minWidthProperty().bind(right.widthProperty());
        TimerView t2 = new TimerView(false, 3789);
        t2.minHeightProperty().bind(right.widthProperty().multiply(0.53));
        t2.maxHeightProperty().bind(right.widthProperty().multiply(0.53));
        t2.maxWidthProperty().bind(right.widthProperty());
        t2.minWidthProperty().bind(right.widthProperty());
        t2.setPrefWidth(right.getWidth());
        s4.getChildren().add(t1);
        s6.getChildren().add(t2);
        
        //initialize menu
        //TODO: DISABLE WHEN IS CLICKED AND NO MOVE IS MADE (DECIDE WHICH FLAG USE)
        save = new GameMenuLine("Save");
        save.setOnMouseClicked(e->{
            saveView();
            player.play();
        });
        back = new GameMenuLine("Back");
        back.setOnMouseClicked(e->{
            ScreenController.getIstance().activate("MainMenu");
        });
        sound = new GameMenuLine("Sound");
        sound.setOnMouseClicked(e->{
            if(player.getStatus() == Status.PLAYING) {
                player.pause();
            } else {
                player.play();
            }
        });
        menu = new GameMenuContainer(save, sound, back);
        s5.getChildren().add(menu);            
        //adding the scene to the controller and switching to it
        ScreenController.getIstance(new Scene(new BorderPane())).addScreen("ChessBoard", chess );
        ScreenController.getIstance(new Scene(new BorderPane())).activate("ChessBoard");       
        //Manage the window closing event to save the game state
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
                if(saveView() == 1) {
                    player.stop();
                    Platform.exit();
                } else {
                    player.play();
                }
            } else {
                Platform.exit();
            }
        });
        resize();
    }
    
    private static int saveView() {
        player.pause();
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
            controller.saveGame(file);
            return 1;
        }
        return 0;
    }
    
    
    public static void resize() {
    	stageWidth = Main.getStageWidth();
    	stageHeight = Main.getStageHeight();
    	if(right != null && leftPane != null && center != null && Chessboard != null) {
	    	right.setPrefSize(stageWidth * MARGIN_PROPORTION, stageHeight);
	    	leftPane.setPrefSize(stageWidth * MARGIN_PROPORTION, stageHeight);
	        if(stageHeight > stageWidth) {
	        	center.setPrefSize(stageWidth * CHESSBOARD_PROPORTION, stageWidth * CHESSBOARD_PROPORTION);
	        	Chessboard.setPrefSize(stageWidth * CHESSBOARD_PROPORTION, stageWidth * CHESSBOARD_PROPORTION);
	        } else {
	        	center.setPrefSize(stageHeight * CHESSBOARD_PROPORTION, stageHeight * CHESSBOARD_PROPORTION);
	        	Chessboard.setPrefSize(stageHeight * CHESSBOARD_PROPORTION, stageHeight * CHESSBOARD_PROPORTION);
	        }
	        
	        for(int i = 0; i < ROW_LENGTH; i++) {
	        	for(int j = 0; j < ROW_LENGTH; j++) {
	        		double size = Math.min(Main.getStageWidth() * CHESSBOARD_PROPORTION , Main.getStageHeight()) / ROW_LENGTH;
	        		Chessboard.getTable()[i][j].setPrefSize(size, size);
	        		Chessboard.getTable()[i][j].resize();
	        	}
	        }
	        save.resize();
	        back.resize();
	        sound.resize();
	        menu.resize();
    	}

    }
    
    public static void addTakenpiece(Piece p) {
        lists.addPiece(p);
    }
    
    public static void addLog(Piece p, MoveInfo m) {
        System.out.println("adding log gameview");
        lists.addLog(p, m);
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
    
    /*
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
    
    */
    
    
    private static BorderPane createLogChess() {
        final BorderPane chess = new BorderPane();
        //center of the view: the chessboard
        final ChessboardView chessboard = new ChessboardView(true, null);
        chessboard.disabelAllSpaces();
        final StackPane center = new StackPane(chessboard);
        //TODO: Call get history from the game
        //BoardController.loadPositions(Game.getIstance().saveChessboardState(), chessboard);
        chess.setCenter(center);
        chess.setPrefSize(Main.getStageWidth() * CHESSBOARD_PROPORTION, Main.getStageHeight() * CHESSBOARD_PROPORTION);
        return chess;
    }
    
}
