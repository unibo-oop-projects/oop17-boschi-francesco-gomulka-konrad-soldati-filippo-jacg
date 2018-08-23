package justAnotherChessGame.controller;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class BoardController {

    
    public static void logClicked(int index) {
        BorderPane pane = new BorderPane();
        Scene scene = new Scene(pane);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.show();  
    }
}
