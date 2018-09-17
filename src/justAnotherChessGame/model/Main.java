package justAnotherChessGame.model;

import java.io.IOException;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import justAnotherChessGame.controller.ScreenController;
import justAnotherChessGame.util.ImageGenerator;
import justAnotherChessGame.view.BoxView;
import justAnotherChessGame.view.GameView;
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
        //primaryStage.sizeToScene();
	    primaryStage.setMinHeight(300);
	    primaryStage.setMinWidth(300);
        primaryStage.setScene(scene);
        ImageGenerator.IconGenerator(primaryStage, "Icon.png");
        primaryStage.setResizable(true);
        mainStage = primaryStage;
        mainStage.widthProperty().addListener((obs, oldVal, newVal) -> {
            BoxView.resize();
            GameView.resize();
       });

        mainStage.heightProperty().addListener((obs, oldVal, newVal) -> {
            BoxView.resize();
            GameView.resize();
       });
        primaryStage.show();
	}
	
	public static double getStageWidth() {
		return mainStage.getWidth();
	}
	
	public static double getStageHeight() {
		return mainStage.getHeight();
	}
	
	public static Stage getStage() {
	    return mainStage;
	}
		
		
	public static void main(final String[] args) {
		launch(args);
	}
}
