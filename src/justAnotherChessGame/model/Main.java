package justAnotherChessGame.model;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import justAnotherChessGame.view.MainView;

public class Main extends Application {
        
        private static Stage primaryStage;
        
	@Override
	public void start(Stage stage) throws IOException {
	    primaryStage = stage;
	    Pane pane = (Pane)MainView.createContent();
	    Scene scene = new Scene(pane);
            primaryStage.setTitle("JUST ANOTHER CHESS GAME");
            //controller creation
            ScreenController.getIstance(scene);
            //view add to the controller
            ScreenController.getIstance(scene).addScreen("MainMenu", pane);
            primaryStage.sizeToScene();
            primaryStage.setScene(scene);
            primaryStage.show();
            System.out.println(primaryStage.getHeight());
            System.out.println(primaryStage.getWidth());
            System.out.println(scene.getHeight());
            System.out.println(scene.getWidth());
	}
		
		
	public static void main(String[] args) {
		launch(args);
	}
}
