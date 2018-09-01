package justAnotherChessGame.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class ImageGenerator {
    
    public static ImageView generateImage(String path) {
        Image img = null;
        ImageView imageView = new ImageView();
        try (InputStream is = Files.newInputStream(Paths.get("res/img/" + path))) {
            img = new Image(is);
        } catch (IOException e) {
            System.out.println("Couldn't load " + Paths.get("res/img/" + path) +" image");
        }
        imageView.setImage(img);
        return imageView;
    }
    
    public static void IconGenerator(Stage stage ,String path) {
        try(InputStream is = Files.newInputStream(Paths.get("res/img/" + path))){
            final Image img = new Image(is);
            stage.getIcons().add(img);
        } catch(IOException e) {
            System.out.println("Couldn't load image" + Paths.get("res/img/" + path));
        }
    }
}
