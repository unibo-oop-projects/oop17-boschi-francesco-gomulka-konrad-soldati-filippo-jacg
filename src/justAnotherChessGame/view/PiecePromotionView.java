package justAnotherChessGame.view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.stage.Stage;
import justAnotherChessGame.model.Piece;

public class PiecePromotionView {
    public static void createPromotionView(boolean color, Piece p) {
            Stage stage = new Stage();
            AnchorPane root = new AnchorPane();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.sizeToScene();
            stage.setResizable(false);
            try(InputStream is = Files.newInputStream(Paths.get("res/img/Icon.png"))){
                Image img = new Image(is);
                stage.getIcons().add(img);
            } catch(IOException e) {
                System.out.println("Couldn't load image" + Paths.get("res/img/Icon.png"));
            }
            stage.setTitle("PAWN PROMOTION");
            root.getStylesheets().add("justAnotherChessGame/view/style.css");
            List<String> list;           
            ListView<String> listview = new ListView<String>();
            listview.setOrientation(Orientation.HORIZONTAL);  
            if(!color) {
                list = Arrays.asList("black_tKing", "black_tQueen", "black_tBishop", "black_tKnight", "black_tRook"); 
            } else {
                list = Arrays.asList("white_tKing", "white_tQueen", "white_tBishop", "white_tKnight", "white_tRook"); 
            }
            for(String s : list) {
                listview.getItems().add(s);
            }
            listview.setCellFactory(e -> new ListCell<String>() {
                private ImageView imageView = new ImageView();
                @Override
                public void updateItem(String item, boolean empty) {
                    Image img = null;
                    super.updateItem(item, empty);
                    if (empty) {
                        setGraphic(null);
                    } else {
                        try(InputStream is = Files.newInputStream(Paths.get("res/img/"+item+".png"))){
                            img = new Image(is);                
                        } catch(IOException e) {
                            System.out.println("Couldn't load image" + Paths.get("res/img/"+item+".png"));
                        }        
                        // true makes this load in background
                        // see other constructors if you want to control the size, etc 
                        imageView.setImage(img);
                        setGraphic(imageView);
                    }
                }
            });
            Image img = null;
            try(InputStream is = Files.newInputStream(Paths.get("res/img/wood.jpg"))){
                img = new Image(is);                
            } catch(IOException e) {
                System.out.println("Couldn't load image"+ Paths.get("res/img/wood.png"));
            }        
            listview.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
            listview.setPrefSize(400, 280);
            root.setPrefSize(400, 280);
            root.getChildren().add(listview);
            stage.show();
            
        }
    }
