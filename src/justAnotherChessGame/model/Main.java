package justAnotherChessGame.model;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import justAnotherChessGame.controller.ScreenController;
import justAnotherChessGame.util.ImageGenerator;
import justAnotherChessGame.view.MainView;

public class Main extends Application {
        
        private static Stage mainStage;
        
	@Override
	public void start(final Stage stage) throws IOException {
	    Stage primaryStage;
	    primaryStage = stage;
	    final Pane pane = (Pane)MainView.createContent();
	    final Scene scene = new Scene(pane);
	    primaryStage.setTitle("JUST ANOTHER CHESS GAME");
	    //controller creation
	    ScreenController.getIstance(scene);
            //view add to the controller
	    ScreenController.getIstance(scene).addScreen("MainMenu", pane);
            primaryStage.sizeToScene();
            primaryStage.setScene(scene);
            ImageGenerator.IconGenerator(primaryStage, "Icon.png");
            primaryStage.setResizable(false);
            mainStage = primaryStage;
            primaryStage.show();
	}
	
	public static Stage getStage() {
	    return mainStage;
	}
		
		
	public static void main(final String[] args) {
		launch(args);
	}
}
