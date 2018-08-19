package justAnotherChessGame.model;

import java.io.File;
import java.util.HashMap;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;

public class ScreenController {
    
    private static ScreenController istanza;
    private HashMap<String, Pane> screenMap = new HashMap<>();
    private static Scene main;
        
    private ScreenController(Scene main) {
        ScreenController.main = main;
        //File file = new File("justAnotherChessGame/view/style.css");
        //System.out.println(file.getAbsolutePath());
        ScreenController.main.getStylesheets().add("justAnotherChessGame/view/style.css");
    }

    public static ScreenController getIstance(Scene scene) {
        //System.out.println(main);
        if(istanza == null) {
            System.out.println("Creating new screenController");
            istanza = new ScreenController(scene);
        }
        return istanza;
    }
    
    public void resizeScreen(double width, double height) {
        //main.getWindow().setWidth(width);
        //main.getWindow().setHeight(height);
        System.out.println(main.getWindow().getHeight());
        System.out.println(main.getWindow().getWidth());
        System.out.println(main.getHeight());
        System.out.println(main.getWidth());
    }
    
    public void addScreen(String name, Pane pane){
         screenMap.put(name, pane);
    }

    public void removeScreen(String name){
        screenMap.remove(name);
    }

    public void activate(String name){
        main.setRoot( screenMap.get(name) );
    }
}
