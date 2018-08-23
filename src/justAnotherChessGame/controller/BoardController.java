package justAnotherChessGame.controller;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import justAnotherChessGame.model.ChessBoard;
import justAnotherChessGame.view.GameView;

public class BoardController {

    
    public static void logClicked(int index) {
        AnchorPane pane = new AnchorPane();
        pane.setPrefSize(768, 768);
        Scene scene = new Scene(pane);
        Stage stage = new Stage();
        stage.setTitle("Review");    
        pane.getChildren().add(GameView.createLogView());
        try(InputStream is = Files.newInputStream(Paths.get("res/img/Icon.png"))){
            Image img = new Image(is);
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
