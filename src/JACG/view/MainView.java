package JACG.view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.application.*;
import javafx.stage.*;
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

public class MainView extends Application{
        MainViewController controller = new MainViewController();
        private Parent createContent() {
                Pane root = new Pane();
                root.setId("rootPane");
                root.setPrefSize(1050, 600);
                
                try(InputStream is = Files.newInputStream(Paths.get("res/bg.jpg"))){
                        ImageView img = new ImageView(new Image(is));
                        img.setFitWidth(1050);
                        img.setFitHeight(600);
                        root.getChildren().add(img);
                }
                catch(IOException e) {
                        System.out.println("Couldn't load image");
                }
                
                Title title = new Title ("J-A-C-G");
                title.setTranslateX(50);
                title.setTranslateY(200);
                MenuItem newGame = new MenuItem("NEW GAME");
                newGame.setOnMouseClicked(e->controller.createNewGame());
                MenuItem loadGame=new MenuItem("LOAD GAME");
                loadGame.setOnMouseClicked(e->controller.loadGame());
                MenuItem gameMode=new MenuItem("GAME MODE");
                gameMode.setOnMouseClicked(e->controller.gameMode());
                MenuItem exit=new MenuItem("EXIT");
                exit.setOnMouseClicked(e->System.exit(0));
                MenuBox vbox = new MenuBox(newGame,loadGame,gameMode,exit);
                                
                vbox.setTranslateX(100);
                vbox.setTranslateY(300);
                
                root.getChildren().addAll(title,vbox);
                
                return root;              
        }
        @Override
        public void start(Stage primaryStage) throws Exception{
                Scene scene = new Scene(createContent());
                primaryStage.setTitle("JUST ANOTHER CHESS GAME");
                primaryStage.setScene(scene);
                primaryStage.show();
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
        
        private static class MenuBox extends VBox{
                public MenuBox(MenuItem...items) {
                        getChildren().add(createSeperator());
                        
                        for(MenuItem item : items) {
                                getChildren().addAll(item, createSeperator());
                        }
                }
                
                private Line createSeperator() {
                        Line sep = new Line();
                        sep.setEndX(255);
                        sep.setStroke(Color.rgb(188, 202, 224));
                        return sep;
                }
                
        }
        

        private static class MenuItem extends StackPane{
                public MenuItem(String name) {
                        LinearGradient gradient = new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE, new Stop[] { 
                                new Stop(0, Color.DARKBLUE),
                                new Stop(0.1, Color.BLACK),
                                new Stop(0.9, Color.BLACK),
                                new Stop(1, Color.DARKBLUE)
                                
                        });
                        
                        Rectangle bg = new Rectangle(200,30);
                        bg.setOpacity(0.3);
                        
                        Text text = new Text(name);
                        text.setFill(Color.DARKGREY);
                        text.setFont(Font.font("Times New Roman", FontWeight.SEMI_BOLD,20));
                        
                        setAlignment(Pos.CENTER);
                        getChildren().addAll(bg, text);
                        setOnMouseEntered(event -> {
                                bg.setFill(gradient);
                                text.setFill(Color.WHITE);
                                
                        });
                        
                        setOnMouseExited(event -> {
                                bg.setFill(Color.BLACK);
                                text.setFill(Color.DARKGREY);
                        });
                        setOnMousePressed(event -> {
                                bg.setFill(Color.rgb(66, 163, 24));
                                
                        });
                        
                        setOnMouseReleased(event -> {
                                bg.setFill(gradient);
                        });
                        
                        }
                }

        public static void main(String[] args) {
                
                launch(args);
        }
}