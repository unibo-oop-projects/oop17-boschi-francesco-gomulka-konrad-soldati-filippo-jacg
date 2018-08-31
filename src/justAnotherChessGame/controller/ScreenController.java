package justAnotherChessGame.controller;

import java.util.HashMap;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import justAnotherChessGame.util.AudioPlayer;

public final class ScreenController {
    
    private static ScreenController istanza;
    private final HashMap<String, Pane> screenMap = new HashMap<>();
    private final Scene main;
        
    private ScreenController(final Scene main) {
        this.main = main;
        this.main.getStylesheets().add("justAnotherChessGame/view/style.css");
    }

    public static ScreenController getIstance(final Scene scene) {
        //System.out.println(main);
        if(istanza == null) {
            System.out.println("Creating new screenController");
            istanza = new ScreenController(scene);
        }
        return istanza;
    }
    
    public static ScreenController getIstance() {
       return getIstance(new Scene(new BorderPane()));
    }
    
    public void resizeScreen(final double width, final double height) {
        main.getWindow().setWidth(width);
        main.getWindow().setHeight(height);
    }
    
    public void addScreen(final String name, final Pane pane){
         screenMap.put(name, pane);
    }

    public void removeScreen(final String name){
        screenMap.remove(name);
    }

    public void activate(final String name){
        main.setRoot( screenMap.get(name) );
    }
}
