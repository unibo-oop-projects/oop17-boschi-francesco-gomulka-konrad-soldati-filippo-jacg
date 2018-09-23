package justAnotherChessGame.model;

import java.io.IOException;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import justAnotherChessGame.controller.ControllerImpl;
import justAnotherChessGame.util.ImageGenerator;
import justAnotherChessGame.view.MainView;
import justAnotherChessGame.view.ScreenController;

public class Main extends Application {
    private static Stage mainStage;    
	@Override
	public void start(final Stage primaryStage) throws IOException {
	    final Pane pane = (Pane)MainView.createContent();
	    final Scene scene = new Scene(pane);
	    primaryStage.setTitle("JUST ANOTHER CHESS GAME");
	    //controller creation
	    
        //view add to the controller
	    ScreenController.getIstance().addScreen("MainMenu", pane);
	    ScreenController.getIstance().setScene(scene);
    	primaryStage.setMinHeight(490);
    	primaryStage.setMinWidth(490);
        primaryStage.setScene(scene);
        ImageGenerator.iconGenerator(primaryStage, "Icon.png");
        primaryStage.setResizable(true);
        mainStage = primaryStage;
        mainStage.widthProperty().addListener((obs, oldVal, newVal) -> {
            if(ControllerImpl.view != null) {
                ControllerImpl.view.resize();
            }
            MainView.resize();
        });
        mainStage.heightProperty().addListener((obs, oldVal, newVal) -> {
            if(ControllerImpl.view != null) {
                ControllerImpl.view.resize();
            }
            MainView.resize();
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
