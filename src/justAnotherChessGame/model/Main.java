package justAnotherChessGame.model;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import justAnotherChessGame.controller.ScreenController;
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
            primaryStage.setResizable(false);
            primaryStage.show();
	}
		
		
	public static void main(String[] args) {
		launch(args);
	}
}
