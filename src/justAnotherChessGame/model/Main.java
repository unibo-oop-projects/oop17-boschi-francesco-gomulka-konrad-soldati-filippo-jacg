package justAnotherChessGame.model;

import java.io.IOException;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import justAnotherChessGame.controller.ControllerImpl;
import justAnotherChessGame.controller.MainMenuController;
import justAnotherChessGame.controller.MainMenuControllerImpl;
import justAnotherChessGame.util.ImageGenerator;
import justAnotherChessGame.view.ScreenController;

/**
 * Class used to start the application
 */
public class Main extends Application {
    private static Stage mainStage;    
    @Override
    public void start(final Stage primaryStage) throws IOException {

        //keep track of the stage because will be used by other classes to get the size
        setStage(primaryStage);

        //Stage set up
        primaryStage.setTitle("JUST ANOTHER CHESS GAME");
        primaryStage.setMinHeight(490);
        primaryStage.setMinWidth(490);
        primaryStage.setResizable(true);
        ImageGenerator.iconGenerator(primaryStage, "Icon.png");
        //create main view controller
        MainMenuController controller = new MainMenuControllerImpl();
        Pane pane = controller.createMainMenuView();
        Scene scene = new Scene(pane);

        primaryStage.setScene(scene);
        ScreenController.getIstance().setScene(scene);
        ScreenController.getIstance().addScreen("MainMenu", pane);
        ScreenController.getIstance().activate("MainMenu");

        //Resize event manage
        mainStage.widthProperty().addListener((obs, oldVal, newVal) -> {
            if(ControllerImpl.view != null) {
                ControllerImpl.view.resize();
            }
            controller.resize();
        });
        mainStage.heightProperty().addListener((obs, oldVal, newVal) -> {
            if(ControllerImpl.view != null) {
                ControllerImpl.view.resize();
            }
            controller.resize();
        });      
        primaryStage.show();
    }
    
    /**
     * Function used to set the stage. Can't be done directly because would be a static assignment via non static method.
     * @param stage
     */
    private static void setStage(Stage stage) {
        mainStage = stage;
    }

    /**
     * Function used to get the width of the window.
     * @return: The window width.
     */
    public static double getStageWidth() {
        return mainStage.getWidth();
    }

    /**
     * Function used to get the height of the window.
     * @return: The window height.
     */
    public static double getStageHeight() {
        return mainStage.getHeight();
    }

    /**
     * Function used to get the stage.
     * @return: Return the stage.
     */
    public static Stage getStage() {
        return mainStage;
    }


    public static void main(final String[] args) {
        launch(args);
    }
}
