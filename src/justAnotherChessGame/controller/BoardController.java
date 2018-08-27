package justAnotherChessGame.controller;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import justAnotherChessGame.view.GameView;

public final class BoardController {
   
    public static void logClicked(final int index) {
        final AnchorPane pane = new AnchorPane();
        pane.setPrefSize(768, 768);
        final Scene scene = new Scene(pane);
        final Stage stage = new Stage();
        stage.setTitle("Review");    
        pane.getChildren().add(GameView.createLogView());
        try(InputStream is = Files.newInputStream(Paths.get("res/img/Icon.png"))){
            final Image img = new Image(is);
            stage.getIcons().add(img);
        } catch(IOException e) {
            System.out.println("Couldn't load image" + Paths.get("res/img/Icon.png"));
        }
        scene.getStylesheets().add("justAnotherChessGame/view/style.css");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();  
    }
}
