package justAnotherChessGame.view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import justAnotherChessGame.controller.MainViewController;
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
                Pane root = new Pane();
                root.setId("rootPane");
                root.setPrefSize(1024, 768);
                
                try(InputStream is = Files.newInputStream(Paths.get("res/bg.jpg"))){
                        ImageView img = new ImageView(new Image(is));                
                        img.setFitWidth(1024);
                        img.setFitHeight(768);
                        root.getChildren().add(img);
                }
                catch(IOException e) {
                        System.out.println("Couldn't load image");
                }
                
                Title title = new Title ("J-A-C-G");
                title.setTranslateX(70);
                title.setTranslateY(200);
                MenuLine newGame = new MenuLine("NEW GAME");
                newGame.setOnMouseClicked(e-> {
                    MainViewController.createNewGame();
                });
                MenuLine loadGame=new MenuLine("LOAD GAME");
                loadGame.setOnMouseClicked(e->controller.loadGame());
                MenuLine gameMode=new MenuLine("GAME MODE");
                gameMode.setOnMouseClicked(e->controller.gameMode());
                MenuLine exit=new MenuLine("EXIT");
                exit.setOnMouseClicked(e->System.exit(0));
                MenuContainer vbox = new MenuContainer(newGame,loadGame,gameMode,exit);
                                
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
                public MenuContainer(MenuLine...items) {
                        getChildren().add(createSeperator());                      
                        for(MenuLine item : items) {
                                getChildren().addAll(item, createSeperator());
                        }
                }
                
                private Line createSeperator() {
                        Line sep = new Line();
                        sep.setEndX(200);
                        sep.setStroke(Color.rgb(188, 202, 224));
                        return sep;
                }
                
        }
        
        private static class MenuLine extends StackPane{
                public MenuLine(String name) {
                    
                        LinearGradient gradient = new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE, new Stop[] { 
                                new Stop(0, Color.GHOSTWHITE),
                                new Stop(0.1, Color.BLACK),
                                new Stop(0.9, Color.BLACK),
                                new Stop(1, Color.GHOSTWHITE)
                                
                        });
                        
                        Rectangle background = new Rectangle(200,30);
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
                            background.getScene().setCursor(Cursor.DEFAULT);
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