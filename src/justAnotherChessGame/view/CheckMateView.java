package justAnotherChessGame.view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class CheckMateView {
    public static void showCheckMateView(boolean color) {
        Stage stage = new Stage();
        BorderPane main = new BorderPane();
        main.setPrefSize(300, 100);
        StackPane top = new StackPane(new Title("CHECKMATE"));
        StackPane bot = new StackPane(generateImage(true));
        bot.setStyle("-fx-background-color: rgb(207,181,59)");
        top.setPrefSize(300, 50);
        bot.setPrefSize(300, 50);
        main.setTop(top);
        main.setCenter(bot);
        Scene scene = new Scene(main);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    
    private static class Title extends StackPane {
        public Title(final String name) {
            final Rectangle bg = new Rectangle(300, 50);
            bg.setStroke(Color.LIGHTCYAN);
            bg.setStrokeWidth(0);
            bg.setFill(Color.rgb(222,184,135));
            
            final Text text = new Text(name);
            text.setFill(Color.BLACK);
            text.setFont(Font.font("Terminator Two", FontWeight.SEMI_BOLD, 30));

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
