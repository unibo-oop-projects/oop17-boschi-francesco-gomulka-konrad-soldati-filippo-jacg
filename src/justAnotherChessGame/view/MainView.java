package justAnotherChessGame.view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import justAnotherChessGame.controller.MainViewController;
import justAnotherChessGame.util.AudioPlayer;
import justAnotherChessGame.util.FileManagement;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.image.Image;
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
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.*;

        public class MainView {
        static MainViewController controller = new MainViewController();
        public static Parent createContent() {
                
                AudioPlayer.createPlayer("MenuAudio");
                AudioPlayer.setVolume(0.1f);
                AudioPlayer.startPlayer();
                Pane root = new Pane();
                root.setId("rootPane");
                root.setPrefSize(1024, 768);
                
                try(InputStream is = Files.newInputStream(Paths.get("res/img/bg.jpg"))){
                        ImageView img = new ImageView(new Image(is));                
                        img.setFitWidth(1024);
                        img.setFitHeight(768);
                        root.getChildren().add(img);
                }
                catch(IOException e) {
                        System.out.println("Couldn't load image");
                }
                //creating the title
                Title title = new Title ("J-A-C-G");
                title.setTranslateX(70);
                title.setTranslateY(200);
                //creating the popup menu shown after clicking new game
                MenuLine normalMode = new MenuLine("NORMAL", false);
                normalMode.setOnMousePressed(e-> {
                    AudioPlayer.closePlayer();
                    MainViewController.createNewGame();
                });               
                MenuLine blitzMode = new MenuLine("BLITZ", false);
                MenuLine challengeMode = new MenuLine("CHALL", false);
                MenuContainer hiddenBox = new MenuContainer(false, normalMode, blitzMode, challengeMode);               
                hiddenBox.setTranslateX(347);
                hiddenBox.setTranslateY(300);                
                //creating the main menu of the view
                MenuLine newGame = new MenuLine("NEW GAME", true);
                newGame.setOnMouseClicked(e-> {
                    if(!root.getChildren().contains(hiddenBox) && root.getScene() != null) {
                        root.getChildren().add(hiddenBox);
                    }
                });           
                MenuLine loadGame=new MenuLine("LOAD GAME", true);
                loadGame.setOnMouseClicked(e->{
                    if(root.getChildren().contains(hiddenBox) && root.getScene() != null) {
                        root.getChildren().remove(hiddenBox);
                    }
                    AudioPlayer.closePlayer();
                    controller.loadGame();                  
                    });
                MenuLine gameMode=new MenuLine("GAME MODE", true);
                gameMode.setOnMouseClicked(e->{
                    if(root.getChildren().contains(hiddenBox) && root.getScene() != null) {
                        root.getChildren().remove(hiddenBox);
                    }
                    controller.gameMode();}
                );
                MenuLine exit=new MenuLine("EXIT", true);
                exit.setOnMouseClicked(e->System.exit(0));
                MenuContainer vbox = new MenuContainer(true,newGame,loadGame,gameMode,exit);                                           
                vbox.setTranslateX(150);
                vbox.setTranslateY(300);                
                root.getChildren().addAll(title,vbox);               
                return root;              
        }
      
        private static class Title extends StackPane{
                public Title(String name) {
                        Rectangle bg = new Rectangle(375, 60);
                        bg.setStroke(Color.rgb(201, 222, 255));
                        bg.setStrokeWidth(2);
                        bg.setFill(null);
                        
                        Text text = new Text(name);
                        text.setFill(Color.rgb(201, 222, 255));
                        text.setFont(Font.font("Terminator Two", FontWeight.SEMI_BOLD, 50));
                        
                        setAlignment(Pos.CENTER);
                        getChildren().addAll(bg,text);
                }
        }
        
        private static class MenuContainer extends VBox{
                private boolean length = false;
                public MenuContainer(boolean length, MenuLine...items) {
                    this.length = length;
                        getChildren().add(createSeperator(this.length));                      
                        for(MenuLine item : items) {
                                getChildren().addAll(item, createSeperator(this.length));
                        }
                }
                
                private Line createSeperator(boolean flag) {
                        Line sep = new Line();
                        if(flag) {
                            sep.setEndX(200);
                        } else {
                            sep.setEndX(115);
                        }
                        sep.setStroke(Color.rgb(188, 202, 224));
                        return sep;
                }
                
        }
        
        private static class MenuLine extends StackPane{
                public MenuLine(String name, boolean flag) {
                    
                        LinearGradient gradient = new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE, new Stop[] { 
                                new Stop(0, Color.GHOSTWHITE),
                                new Stop(0.1, Color.BLACK),
                                new Stop(0.9, Color.BLACK),
                                new Stop(1, Color.GHOSTWHITE)
                                
                        });
                        
                        
                        Rectangle background = new Rectangle();
                        background.setHeight(30);
                        if(flag) {
                            background.setWidth(200);                            
                        } else {
                            background.setWidth(100);   
                        }
                        background.setOpacity(0.2);
                        
                        Text text = new Text(name);
                        text.setFill(Color.WHITESMOKE);
                        text.setFont(Font.font("November", FontWeight.SEMI_BOLD,20));
                        
                        setAlignment(Pos.CENTER);
                        getChildren().addAll(background, text);
                        
                        setOnMouseEntered(event -> {
                                background.setFill(gradient);
                                text.setFill(Color.ANTIQUEWHITE);
                                background.getScene().setCursor(Cursor.HAND);                             
                        });
                        
                        setOnMouseReleased(event -> {
                            background.setFill(gradient);
                            if(background.getScene() != null){
                                background.getScene().setCursor(Cursor.DEFAULT);
                            }
                        });  
                        
                        setOnMouseExited(event -> {
                            background.setFill(Color.BLACK);
                                text.setFill(Color.WHITESMOKE);
                                //need the check because the method is also called when the mouse is released
                                if(background.getScene() != null){
                                    background.getScene().setCursor(Cursor.DEFAULT);
                                }
                        });
                        
                        setOnMousePressed(event -> {
                            background.setFill(Color.rgb(66, 163, 24));                               
                        });
                        

                        
                        }
                }

}