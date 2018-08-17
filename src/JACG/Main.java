package JACG;

import java.io.IOException;

import JACG.view.MainView;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Main extends Application {

        private Stage primaryStage;
        private AnchorPane mainLayout;
        
	@Override
	public void start(Stage primaryStage) throws IOException {
	    Scene scene = new Scene(MainView.createContent());
            primaryStage.setTitle("JUST ANOTHER CHESS GAME");
            primaryStage.setScene(scene);
            primaryStage.show();
	}
		
	public static void main(String[] args) {
		launch(args);
	}
}
