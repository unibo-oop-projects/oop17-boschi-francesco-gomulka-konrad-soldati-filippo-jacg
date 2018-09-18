package justAnotherChessGame.view;


import justAnotherChessGame.controller.MainViewController;
import justAnotherChessGame.model.Main;
import justAnotherChessGame.util.AudioPlayer;
import justAnotherChessGame.util.ImageGenerator;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.ObservableList;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class MainView {


    private static Pane root = null;
    private static Title title = new Title("J-A-C-G");
    
    //TODO:CREATE AN ARRAY INSTEAD OF A LIST and use variable instead of magic numbers
    private static MenuLine normalMode;
    private static MenuLine newGame;
    private static MenuLine blitzMode;
    private static MenuLine challengeMode;
    private static MenuLine loadGame;
    private static MenuLine exit;
    private static MenuLine duoLocal;
    private static MenuLine online;
    private static MenuLine singlePlayer;
    
    private static MenuContainer hiddenBox;
    private static MenuContainer hiddenBox2;
    private static MenuContainer vbox;
    private static ImageView img;
    
    public static Parent createContent() {
    	//creating audioPlayer
        AudioPlayer.createPlayer("MenuAudio");
        AudioPlayer.setVolume(0.1);
        AudioPlayer.startPlayer();
        //create the root of the view
        root = new Pane();
        root.setId("rootPane");
        //remove
        //root.setPrefSize(1024, 768);
        img = ImageGenerator.generateImage("bg.jpg");     
        root.getChildren().add(img);

        
        //menu lines of the first hidden menu
        // creating the popup menu shown after clicking new game     
        normalMode = new MenuLine("NORMAL", false);
        normalMode.setOnMousePressed(e -> {
            if (!root.getChildren().contains(hiddenBox2) && root.getScene() != null) {
                root.getChildren().add(hiddenBox2);
            }
       });
        blitzMode = new MenuLine("BLITZ", false);
        challengeMode = new MenuLine("CHALL", false);
        
        //menu lines of the second hidden menu
        duoLocal = new MenuLine("DUO LOCAL", false);
        duoLocal.setOnMousePressed(e->{
            //TODO: CREATE A NEW GAME WITH TWO LOCAL PLAYER
        });
        online = new MenuLine("ONLINE", false);
        online.setOnMousePressed(e->{
            //TODO:CREATE ONLINE GAME
        });
        singlePlayer = new MenuLine("SOLO", false);
        singlePlayer.setOnMousePressed(e->{
            AudioPlayer.closePlayer();
            removeMenu(root.getChildren(), true);
            removeMenu(root.getChildren(), false);
            MainViewController.createNewGame();
        });
        hiddenBox = new MenuContainer(2, normalMode, blitzMode, challengeMode);
        hiddenBox2 = new MenuContainer(3, singlePlayer, duoLocal, online);
        // creating the main menu of the view
        newGame = new MenuLine("NEW GAME", true);
        newGame.setOnMouseClicked(e -> {
            if (!root.getChildren().contains(hiddenBox) && root.getScene() != null) {
                root.getChildren().add(hiddenBox);
            }
        });
        loadGame = new MenuLine("LOAD GAME", true);
        loadGame.setOnMouseClicked(e -> {
            if (root.getChildren().contains(hiddenBox) && root.getScene() != null) {
                root.getChildren().remove(hiddenBox);
            }
            generateFileChooser(Main.getStage());
        });
        exit = new MenuLine("EXIT", true);
        exit.setOnMouseClicked(e -> System.exit(0));
        vbox = new MenuContainer(1, newGame, loadGame, exit);     
        root.getChildren().addAll(title, vbox);
        return root;
    }
    
    
    public static void resize() {
    	//resizing and moving title
        title.resize();
        //resizing background
        img.setFitHeight(Main.getStageHeight());
        img.setFitWidth(Main.getStageWidth());
        //resizing menu container
        vbox.resize();
        if(hiddenBox != null) {
            hiddenBox.resize();
        }
        if(hiddenBox2 != null) {
            hiddenBox2.resize();
        }
        //resizing items
        normalMode.resize();
        newGame.resize();
        blitzMode.resize();
        challengeMode.resize();
        loadGame.resize();
        exit.resize();
        duoLocal.resize();
        singlePlayer.resize();
        online.resize();

    	
    }
    
    private static void removeMenu(ObservableList<Node>lista, boolean choice) {
        if(choice == true) {
            lista.remove(hiddenBox);
        } else {
            lista.remove(hiddenBox2);
        }
    }
    
    private static void generateFileChooser(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        
        //Set extension filter
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("xml files (*.xml)", "xml");
        fileChooser.getExtensionFilters().add(extFilter);
        
        //Show save file dialog
        File file = fileChooser.showOpenDialog(stage);
        
        if(file != null){
            AudioPlayer.closePlayer();
            MainViewController.loadGame(file);
        }
    }

    private static class Title extends StackPane {
    	private Rectangle bg;
    	private Text text;
        public Title(final String name) {
            bg = new Rectangle();
            bg.setStroke(Color.rgb(201, 222, 255));
            bg.setStrokeWidth(2);
            bg.setFill(null);
            text = new Text(name);
            text.setFill(Color.rgb(201, 222, 255));

            setAlignment(Pos.CENTER);
            getChildren().addAll(bg, text);
        }
        
        public void resize( ) {
            double width = Main.getStageWidth();
            this.setTranslateX(Main.getStageWidth() * 0.10);
            this.setTranslateY(Main.getStageHeight() * 0.20);
            this.bg.setWidth(width * 0.3);
            this.bg.setHeight(width * 0.3 / 3.5);  
            this.text.setFont(Font.font("Terminator Two", FontWeight.SEMI_BOLD, width * 0.2 / 3.5 - 10));        
        }
    }
    
    private static class MenuContainer extends VBox {
        private final int marker;
        private List<Line> list;
        public MenuContainer(final int marker, final MenuLine... items) {
            this.marker = marker;
            int number = items.length;           
            list = new ArrayList<Line>();          
            //add one separator for each menuitem
            for(int i = 0; i < number; i++) {
                list.add(createSeperator(this.marker));
            }
            //add the first separator
            list.add(createSeperator(this.marker));
            //now add all the separator to the view
            getChildren().add(list.get(list.size() - 1));
            int index = 0;
            for (final MenuLine item : items) {
                getChildren().addAll(item, list.get(index++));
            }
        }

        private Line createSeperator(final int marker) {
            final Line sep = new Line();
            sep.setStroke(Color.rgb(188, 202, 224));
            sep.setStrokeWidth(2);
            return sep;
        }
        
        public void resize() {
            this.list.forEach(e->{
                if(this.marker == 1) {
                    e.setEndX(Main.getStageWidth() * 0.2);
                    this.setTranslateX(Main.getStageWidth() * 0.15);
                    this.setTranslateY(Main.getStageHeight() * 0.4);
                } else if(this.marker == 2) {
                    e.setEndX(Main.getStageWidth() * 0.15);
                    this.setTranslateX(Main.getStageWidth() * 0.38);
                    this.setTranslateY(Main.getStageHeight() * 0.4);
                } else {
                    e.setEndX(Main.getStageWidth() * 0.15);
                    this.setTranslateX(Main.getStageWidth() * 0.56);
                    this.setTranslateY(Main.getStageHeight() * 0.4);
                }
            });

        }
    }

    private static class MenuLine extends StackPane {
    	private Rectangle bg = null;
    	private Text text = null;
    	private boolean flag;
    	
        public MenuLine(final String name, final boolean flag) {
            this.flag = flag;
            final LinearGradient gradient = new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                    new Stop[] { new Stop(0, Color.GHOSTWHITE), new Stop(0.1, Color.BLACK), new Stop(0.9, Color.BLACK),
                            new Stop(1, Color.GHOSTWHITE)

                    });
            bg = new Rectangle();
            bg.setOpacity(0.2);

            text = new Text(name);
            text.setFill(Color.WHITESMOKE);


            setAlignment(Pos.CENTER);
            getChildren().addAll(bg, text);

            setOnMouseEntered(event -> {
            	bg.setFill(gradient);
                text.setFill(Color.ANTIQUEWHITE);
                bg.getScene().setCursor(Cursor.HAND);
            });

            setOnMouseReleased(event -> {
            	bg.setFill(gradient);
                if (bg.getScene() != null) {
                	bg.getScene().setCursor(Cursor.DEFAULT);
                }
            });

            setOnMouseExited(event -> {
            	bg.setFill(Color.BLACK);
                text.setFill(Color.WHITESMOKE);
                // need the check because the method is also called when the mouse is released
                if (bg.getScene() != null) {
                	bg.getScene().setCursor(Cursor.DEFAULT);
                }
            });

            setOnMousePressed(event -> {
            	bg.setFill(Color.rgb(66, 163, 24));
            });

        }
        
        public void resize() {
            if(this.flag) {
                this.bg.setWidth(Main.getStageWidth() * 0.2);
                this.bg.setHeight(Main.getStageHeight() * 0.04);
            } else {
                this.bg.setWidth(Main.getStageWidth() * 0.15);
                this.bg.setHeight(Main.getStageHeight() * 0.04);
            }
            this.text.setFont(Font.font("November", FontWeight.SEMI_BOLD, Main.getStageHeight() * 0.025));
        }
        
    }

}