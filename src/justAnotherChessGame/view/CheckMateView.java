package justAnotherChessGame.view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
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
import justAnotherChessGame.controller.ScreenController;
import justAnotherChessGame.model.Game;

public class CheckMateView {
    public static void showCheckMateView(boolean color) {
        Stage stage = new Stage();
        BorderPane main = new BorderPane();
        main.setStyle("-fx-background-color:rgb(204, 255, 255)");
        main.setPrefSize(333, 80);
        StackPane left = new StackPane(generateImage(true));
        StackPane right = new StackPane(generateImage(true));
        StackPane center = new StackPane(new Title("CHECKMATE!"));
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
        try(InputStream is = Files.newInputStream(Paths.get("res/img/Icon.png"))){
            final Image img = new Image(is);
            stage.getIcons().add(img);
        } catch(IOException e) {
            System.out.println("Couldn't load image" + Paths.get("res/img/Icon.png"));
        }
        stage.setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override
            public void handle(WindowEvent event) {
                ScreenController.getIstance(new Scene(new BorderPane())).activate("MainMenu");
                Game.endGame();
            }
        });
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();
    }
    
    private static class Title extends StackPane {
        public Title(final String name) {
            final Rectangle bg = new Rectangle(133, 80);
            //bg.setStroke(Color.LIGHTCYAN);
            //bg.setStrokeWidth(0);
            bg.setFill(Color.rgb(230, 255, 255));
            
            final Text text = new Text(name);
            text.setFill(Color.BLACK);
            text.setFont(Font.font("Terminator Two", FontWeight.SEMI_BOLD, 20));

            setAlignment(Pos.CENTER);
            getChildren().addAll(bg, text);
        }
    }
    
    private static ImageView generateImage(boolean color) {
        Image img = null;
        ImageView imageView = new ImageView();
        try (InputStream is = Files.newInputStream(Paths.get("res/img/" + (color != true? "blackCheckMate" : "whiteCheckMate") + ".png"))) {
            img = new Image(is);
        } catch (IOException e) {
            System.out.println("Couldn't load image checkmate image");
        }                
        imageView.setImage(img);
        imageView.setFitHeight(300);
        imageView.setFitWidth(50);
        imageView.setPreserveRatio(true);
        return imageView;
    }
}
