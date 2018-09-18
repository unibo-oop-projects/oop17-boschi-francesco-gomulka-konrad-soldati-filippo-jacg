package justAnotherChessGame.view;


import justAnotherChessGame.controller.MainViewController;
import justAnotherChessGame.model.Main;
import justAnotherChessGame.util.AudioPlayer;
import justAnotherChessGame.util.ImageGenerator;

import java.io.File;

import javafx.collections.ObservableList;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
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

    private static MenuContainer hiddenBox;
    private static Pane root = null;
    private static Title title = new Title("J--A-C-G");
    private static MenuLine normalMode;
    private static MenuLine newGame;
    private static MenuLine blitzMode;
    private static MenuLine challengeMode;
    private static MenuLine loadGame;
    private static MenuLine exit;
    private static MenuContainer vbox;
    
    public static Parent createContent() {
    	//creating audioPlayer
        AudioPlayer.createPlayer("MenuAudio");
        AudioPlayer.setVolume(0.1);
        AudioPlayer.startPlayer();
        //create the root of the view
        root = new Pane();
        root.setId("rootPane");
        //remove
        root.setPrefSize(1024, 768);
        ImageView img = ImageGenerator.generateImage("bg.jpg");
        //remove
        img.setFitWidth(1024);
        img.setFitHeight(768);
        
        root.getChildren().add(img);
        // creating the title
        
        //change
        title.setTranslateX(70);
        title.setTranslateY(200);
        // creating the popup menu shown after clicking new game     
        normalMode = new MenuLine("NORMAL", false);
        normalMode.setOnMousePressed(e -> {
            AudioPlayer.closePlayer();
            removeMenu(root.getChildren());
            MainViewController.createNewGame();
        });
        blitzMode = new MenuLine("BLITZ", false);
        challengeMode = new MenuLine("CHALL", false);
        hiddenBox = new MenuContainer(false, normalMode, blitzMode, challengeMode);
        
        //change
        hiddenBox.setTranslateX(347);
        hiddenBox.setTranslateY(300);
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
        vbox = new MenuContainer(true, newGame, loadGame, exit);
        
        //change
        vbox.setTranslateX(150);
        vbox.setTranslateY(300);
        root.getChildren().addAll(title, vbox);
        return root;
    }
    
    public void resize() {
    	double width = Main.getStageWidth();
    	double height = Main.getStageHeight();
    	
    }
    
    private static void removeMenu(ObservableList<Node>lista) {
        lista.remove(hiddenBox);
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
            final Rectangle bg = new Rectangle(375, 60);
            bg.setStroke(Color.rgb(201, 222, 255));
            bg.setStrokeWidth(2);
            bg.setFill(null);

            text = new Text(name);
            text.setFill(Color.rgb(201, 222, 255));
            text.setFont(Font.font("Terminator Two", FontWeight.SEMI_BOLD, 50));

            setAlignment(Pos.CENTER);
            getChildren().addAll(bg, text);
        }
        
        public Rectangle getBg() {
        	return this.bg;
        }
        
        public Text getText() {
        	return this.text;
        }
    }

    private static class MenuContainer extends VBox {
        private final boolean length;

        public MenuContainer(final boolean length, final MenuLine... items) {
            this.length = length;
            getChildren().add(createSeperator(this.length));
            for (final MenuLine item : items) {
                getChildren().addAll(item, createSeperator(this.length));
            }
        }

        private Line createSeperator(final boolean flag) {
            final Line sep = new Line();
            if (flag) {
                sep.setEndX(200);
            } else {
                sep.setEndX(115);
            }
            sep.setStroke(Color.rgb(188, 202, 224));
            return sep;
        }

    }

    private static class MenuLine extends StackPane {
    	private Rectangle bg = null;
    	
        public MenuLine(final String name, final boolean flag) {
            final LinearGradient gradient = new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                    new Stop[] { new Stop(0, Color.GHOSTWHITE), new Stop(0.1, Color.BLACK), new Stop(0.9, Color.BLACK),
                            new Stop(1, Color.GHOSTWHITE)

                    });
            bg = new Rectangle();
            bg.setHeight(30);
            if (flag) {
            	bg.setWidth(200);
            } else {
            	bg.setWidth(100);
            }
            bg.setOpacity(0.2);

            final Text text = new Text(name);
            text.setFill(Color.WHITESMOKE);
            text.setFont(Font.font("November", FontWeight.SEMI_BOLD, 20));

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
        
		public Rectangle getBg() {
			return this.bg;
		}
        
    }

}