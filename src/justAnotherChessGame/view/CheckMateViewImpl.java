package justAnotherChessGame.view;


import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import justAnotherChessGame.util.ImageGenerator;

public class CheckMateViewImpl implements CheckMateView {
    
    public static void showCheckMateView(boolean color) {
        Stage stage = new Stage();
        BorderPane main = new BorderPane();
        main.setStyle("-fx-background-color:rgb(204, 255, 255)");
        main.setPrefSize(333, 80);
        ImageView imageView = ImageGenerator.generateImage((color != true? "blackCheckMate" : "whiteCheckMate") + ".png");
        ImageView imageView1 = ImageGenerator.generateImage((color != true? "blackCheckMate" : "whiteCheckMate") + ".png");
        imageView.setFitHeight(300);
        imageView.setFitWidth(50);
        imageView.setPreserveRatio(true);
        imageView1.setFitHeight(300);
        imageView1.setFitWidth(50);
        imageView1.setPreserveRatio(true);
        StackPane left = new StackPane(imageView);
        StackPane right = new StackPane(imageView1);
        StackPane center = new StackPane(generateTitle("CHECKMATE"));
        //bot.setStyle("-fx-background-color: rgb(207,181,59)");
        center.setPrefSize(133, 80);
        left.setPrefSize(100, 80);
        right.setPrefSize(100, 80);
        main.setRight(right);
        main.setLeft(left);
        main.setCenter(center);
        Scene scene = new Scene(main);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setTitle("CHECKMATE!");
        ImageGenerator.iconGenerator(stage, "Icon.png");
        stage.setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override
            public void handle(WindowEvent event) {
                ScreenController.getIstance().activate("MainMenu");
                //TODO: to end the game locally, we comunicate to the controller, not to the model
                //Game.endGame();
            }
        });
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();
    }

    /**
     * Function used to create the "title" of the view.
     * @param name: The text of the title.
     * @return: Return the graphic component used as title.
     */
    private static StackPane generateTitle(String name) {
        StackPane result = new StackPane();
        final Rectangle bg = new Rectangle(133, 80);
        bg.setFill(Color.rgb(230, 255, 255));

        final Text text = new Text(name);
        text.setFill(Color.BLACK);
        text.setFont(Font.font("Terminator Two", FontWeight.SEMI_BOLD, 20));

        result.setAlignment(Pos.CENTER);
        result.getChildren().addAll(bg, text);
        return result;
    }      
}
