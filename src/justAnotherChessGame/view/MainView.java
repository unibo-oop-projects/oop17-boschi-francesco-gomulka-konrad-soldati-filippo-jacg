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
    public static Parent createContent() {

        AudioPlayer.createPlayer("MenuAudio");
        AudioPlayer.setVolume(0.1);
        AudioPlayer.startPlayer();
        final Pane root = new Pane();
        root.setId("rootPane");
        root.setPrefSize(1024, 768);
        ImageView img = ImageGenerator.generateImage("bg.jpg");
        img.setFitWidth(1024);
        img.setFitHeight(768);
        root.getChildren().add(img);
        // creating the title
        final Title title = new Title("J-A-C-G");
        title.setTranslateX(70);
        title.setTranslateY(200);
        // creating the popup menu shown after clicking new game
       
        final MenuLine normalMode = new MenuLine("NORMAL", false);
        normalMode.setOnMousePressed(e -> {
            AudioPlayer.closePlayer();
            removeMenu(root.getChildren());
            MainViewController.createNewGame();
        });
        final MenuLine blitzMode = new MenuLine("BLITZ", false);
        final MenuLine challengeMode = new MenuLine("CHALL", false);
        hiddenBox = new MenuContainer(false, normalMode, blitzMode, challengeMode);
        hiddenBox.setTranslateX(347);
        hiddenBox.setTranslateY(300);
        // creating the main menu of the view
        final MenuLine newGame = new MenuLine("NEW GAME", true);
        newGame.setOnMouseClicked(e -> {
            if (!root.getChildren().contains(hiddenBox) && root.getScene() != null) {
                root.getChildren().add(hiddenBox);
            }
        });
        final MenuLine loadGame = new MenuLine("LOAD GAME", true);
        loadGame.setOnMouseClicked(e -> {
            if (root.getChildren().contains(hiddenBox) && root.getScene() != null) {
                root.getChildren().remove(hiddenBox);
            }
            generateFileChooser(Main.getStage());
        });
        final MenuLine exit = new MenuLine("EXIT", true);
        exit.setOnMouseClicked(e -> System.exit(0));
        final MenuContainer vbox = new MenuContainer(true, newGame, loadGame, exit);
        vbox.setTranslateX(150);
        vbox.setTranslateY(300);
        root.getChildren().addAll(title, vbox);
        return root;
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
        public Title(final String name) {
            final Rectangle bg = new Rectangle(375, 60);
            bg.setStroke(Color.rgb(201, 222, 255));
            bg.setStrokeWidth(2);
            bg.setFill(null);

            final Text text = new Text(name);
            text.setFill(Color.rgb(201, 222, 255));
            text.setFont(Font.font("Terminator Two", FontWeight.SEMI_BOLD, 50));

            setAlignment(Pos.CENTER);
            getChildren().addAll(bg, text);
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
        public MenuLine(final String name, final boolean flag) {

            final LinearGradient gradient = new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                    new Stop[] { new Stop(0, Color.GHOSTWHITE), new Stop(0.1, Color.BLACK), new Stop(0.9, Color.BLACK),
                            new Stop(1, Color.GHOSTWHITE)

                    });

            final Rectangle background = new Rectangle();
            background.setHeight(30);
            if (flag) {
                background.setWidth(200);
            } else {
                background.setWidth(100);
            }
            background.setOpacity(0.2);

            final Text text = new Text(name);
            text.setFill(Color.WHITESMOKE);
            text.setFont(Font.font("November", FontWeight.SEMI_BOLD, 20));

            setAlignment(Pos.CENTER);
            getChildren().addAll(background, text);

            setOnMouseEntered(event -> {
                background.setFill(gradient);
                text.setFill(Color.ANTIQUEWHITE);
                background.getScene().setCursor(Cursor.HAND);
            });

            setOnMouseReleased(event -> {
                background.setFill(gradient);
                if (background.getScene() != null) {
                    background.getScene().setCursor(Cursor.DEFAULT);
                }
            });

            setOnMouseExited(event -> {
                background.setFill(Color.BLACK);
                text.setFill(Color.WHITESMOKE);
                // need the check because the method is also called when the mouse is released
                if (background.getScene() != null) {
                    background.getScene().setCursor(Cursor.DEFAULT);
                }
            });

            setOnMousePressed(event -> {
                background.setFill(Color.rgb(66, 163, 24));
            });

        }
    }

}