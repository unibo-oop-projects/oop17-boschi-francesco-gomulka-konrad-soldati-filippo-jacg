package justanotherchessgame.view;

import java.util.HashMap;
import java.util.Map;

import javafx.scene.Scene;
import javafx.scene.layout.Pane;

/**
 * Class used to manage the scene swap without changing the stage.
 */
public final class ScreenController {

    private static ScreenController istance;
    private final Map<String, Pane> screenMap;
    private Scene main;

    /**
     * Private constructor because this class is a singleton.
     */
    private ScreenController() {
    	screenMap = new HashMap<>();    	
    }
    
    public static ScreenController getIstance() {
        if(istance == null) {
            istance = new ScreenController();
        }
        return istance;
    }
    
    public void setScene(final Scene scene) {
    	main = scene;
    	this.main.getStylesheets().add("justAnotherChessGame/view/style.css");
    }

    public void resizeScreen(final double width, final double height) {
        main.getWindow().setWidth(width);
        main.getWindow().setHeight(height);
    }

    public void addScreen(final String name, final Pane pane) {
        screenMap.put(name, pane);
    }

    public void removeScreen(final String name) {
        screenMap.remove(name);
    }

    public void activate(final String name) {
        main.setRoot(screenMap.get(name));
    }
}
