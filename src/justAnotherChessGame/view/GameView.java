package justAnotherChessGame.view;

import java.io.File;
import java.util.Optional;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaPlayer.Status;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.util.Duration;
import justAnotherChessGame.controller.ControllerImpl;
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
    private static TakenListViewImpl lists;
    static //Taken list view was changed so to be initialized everytime a controller is set
    EventHandler<WindowEvent> saveGameEvent;
    private static SplitPane leftPane = null;
    private static SplitPane right = null;
    private static BorderPane chess = null;
    private static ChessboardViewImpl Chessboard = null;
    private static StackPane center = null;   
    private static MediaPlayer player;
    private static TimerViewImpl t1;
    private static TimerViewImpl t2;
    //Controller
    //TODO: Make non static
    private static ControllerImpl controller;
    
    public static void setController(ControllerImpl controller) {
        GameView.controller = controller;
        lists = new TakenListViewImpl(controller);
    }

    /**
     * Function used to create the game view.
     * @param chessboard: The chessboard used in the view.
     * @param controller: The controller used by the chessboard for interactions.
     */
    public static void creategameView(final ChessboardViewImpl chessboard, final ControllerImpl controller) {
        setController(controller);
        Chessboard = chessboard;
        //TODO: ...
        lists = new TakenListViewImpl(controller);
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
        final StackPane s1 = new StackPane(lists.getWhiteList());
        final StackPane s2 = new StackPane(lists.getLogList());
        final StackPane s3 = new StackPane(lists.getBlackList());
        //set the height and width of the left containers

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
        setSideElemLimits(s4);
        setSideElemLimits(s6);
        right.getItems().addAll(s4, s5, s6);
        right.setDividerPositions(0.3f, 0.6f, 0.9f);
        right.setOrientation(Orientation.VERTICAL);
        chess.setRight(right);
        //The event needs to be saved because the stage is the same in both Main and Game view but only the second one has this event, so it must be removed
        saveGameEvent = new EventHandler<WindowEvent>() {
            public void handle(WindowEvent event) {           
                event.consume();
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
            }
        };            
        Main.getStage().addEventFilter(WindowEvent.WINDOW_CLOSE_REQUEST, saveGameEvent);
        //timers
        //TODO: MAKE TIMERS WORKING WITH MODEL TIME
        t1 = new TimerViewImpl(true, 0);
        setSideElemLimits(t1);
        t1.maxWidthProperty().bind(right.widthProperty());
        t1.minWidthProperty().bind(right.widthProperty());
        t2 = new TimerViewImpl(true, 0);
        setSideElemLimits(t2);
        t2.maxWidthProperty().bind(right.widthProperty());
        t2.minWidthProperty().bind(right.widthProperty());
        t2.setPrefWidth(right.getWidth());
        s4.getChildren().add(t1);
        s6.getChildren().add(t2);

        //initialize menu
        save = new GameMenuLine("Save");
        save.setOnMouseClicked(e->{
            //save the game only if it's not already saved
            if(!controller.getSaved()) {
                saveView();
                player.play();
            }
        });
        back = new GameMenuLine("Back");
        back.setOnMouseClicked(e->{
            player.stop();           
            Main.getStage().removeEventFilter(WindowEvent.WINDOW_CLOSE_REQUEST, saveGameEvent);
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
        resize();
        changeTimerState();
    }
    
    /**
     * Function used to start and stop timers.
     */
    public static void changeTimerState() {
        //t1 is runnig, stop it and start t2
        if(t1.getState()) {
            t1.stopTimer();
            t2.startTimer();
            //t2 is running: stop it and run t1
        } else if (t2.getState()) {
            t2.stopTimer();
            t1.startTimer();
        } else {
            //both timer are stopped: is the first time and so the timer t1 must start
            t2.startTimer();
        }
    }
    
    /**
     * Function used to set height limits for left and right column of the view.
     * @param reg: The region we want to set the limits.
     */
    private static void setSideElemLimits(Region reg) {
            reg.maxHeightProperty().bind(leftPane.widthProperty().multiply(0.53));
            reg.minHeightProperty().bind(leftPane.widthProperty().multiply(0.53));
    }

    /**
     * Function used to show the saving view.
     * @return: An integer indicating if the user actually saved the game or he closed the window before saving.
     */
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
            controller.setSaved();
            controller.saveGame(file);
            return 1;
        }
        return 0;
    }

    /**
     * Function used to resize all the graphic components of the game view.
     */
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
                    double size = Math.min(stageWidth * CHESSBOARD_PROPORTION , Main.getStageHeight()) / ROW_LENGTH;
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

    /**
     * Function used to increment the counter of a piece when taken.
     * @param p
     */
    public static void addTakenpiece(Piece p) {
        lists.addPiece(p);
    }

    /**
     * Function used to add a move to the log on the left part of the game view.
     * @param p: Piece moved.
     * @param m: Move performed.
     */
    public static void addLog(Piece p, MoveInfo m) {
        lists.addLog(p, m);
    }

    /**
     * Function used to create the view when a user click on a log.
     * @param cb: The loaded chessboard.
     */
    public static void createLogView(ChessboardViewImpl cb) {
        final Scene scene = new Scene(GameView.createLogChess(cb));
        final Stage stage = new Stage();
        ImageGenerator.iconGenerator(stage, "Icon.png");
        stage.setTitle("Review");    
        scene.getStylesheets().add("justAnotherChessGame/view/style.css");
        stage.setScene(scene);
        stage.sizeToScene();
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();         
    }

    /**
     * Function used to create the log view, shown where a user click any elemtn of the log.
     * @param cb: The chessboard of the log.
     * @return: The entire content used in the scene, in this case a BorderPane.
     */
    private static BorderPane createLogChess(ChessboardViewImpl cb) {
        final BorderPane chess = new BorderPane();
        final StackPane center = new StackPane(cb);
        chess.setCenter(center);
        stageWidth = Main.getStageWidth();
        stageHeight = Main.getStageHeight();    
        if(stageHeight > stageWidth) {
            center.setPrefSize(stageWidth * CHESSBOARD_PROPORTION, stageWidth * CHESSBOARD_PROPORTION);
            cb.setPrefSize(stageWidth * CHESSBOARD_PROPORTION, stageWidth * CHESSBOARD_PROPORTION);
            chess.setPrefSize(stageWidth * CHESSBOARD_PROPORTION, stageWidth * CHESSBOARD_PROPORTION);
        } else {
            center.setPrefSize(stageHeight * CHESSBOARD_PROPORTION, stageHeight * CHESSBOARD_PROPORTION);
            cb.setPrefSize(stageHeight * CHESSBOARD_PROPORTION, stageHeight * CHESSBOARD_PROPORTION);
            chess.setPrefSize(stageWidth * CHESSBOARD_PROPORTION, stageWidth * CHESSBOARD_PROPORTION);
        }                
        for(int i = 0; i < ROW_LENGTH; i++) {
            for(int j = 0; j < ROW_LENGTH; j++) {
                double size = Math.min(stageWidth * CHESSBOARD_PROPORTION , Main.getStageHeight()) / ROW_LENGTH;
                cb.getTable()[i][j].setPrefSize(size, size);
                cb.getTable()[i][j].resize();
            }
        }
        return chess;
    }

}
