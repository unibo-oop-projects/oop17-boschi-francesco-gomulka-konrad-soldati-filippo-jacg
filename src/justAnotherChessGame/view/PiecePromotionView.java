package justAnotherChessGame.view;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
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
import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.util.FileManagement;

public class PiecePromotionView {
    private static boolean readyToClose = false;
    public static void createPromotionView(final BoxView box) {
        final List<String>staticList = Arrays.asList("King", "Queen", "Bishop", "Knight", "Rook");
        final Stage stage = new Stage();
        final BorderPane root = new BorderPane();
        final Scene scene = new Scene(root);
        boolean color;
        stage.setScene(scene);
        stage.sizeToScene();
        stage.setResizable(false);
        try (InputStream is = Files.newInputStream(Paths.get("res/img/Icon.png"))) {
            final Image img = new Image(is);
            stage.getIcons().add(img);
        } catch (IOException e) {
            System.out.println("Couldn't load image" + Paths.get("res/img/Icon.png"));
        }
        stage.setTitle("PAWN PROMOTION");
        root.getStylesheets().add("justAnotherChessGame/view/style.css");
        root.setTop(new Title("Promote your pawn"));
        List<String> list;
        final ListView<String> listview = new ListView<String>();
        root.setCenter(listview);
        listview.setOrientation(Orientation.HORIZONTAL);
        if (!box.getPiece().getColor().equals("white")) {
            color = false;
            list = Arrays.asList("black_tKing", "black_tQueen", "black_tBishop", "black_tKnight", "black_tRook");
        } else {
            color = true;
            list = Arrays.asList("white_tKing", "white_tQueen", "white_tBishop", "white_tKnight", "white_tRook");
        }
        for (final String s : list) {
            listview.getItems().add(s);
        }
        listview.setCellFactory(e -> new ListCell<String>() {
            private ImageView imageView = new ImageView();
            @Override
            public void updateItem(final String item, final boolean empty) {
                Image img = null;
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    try (InputStream is = Files.newInputStream(Paths.get("res/img/" + item + ".png"))) {
                        img = new Image(is);
                    } catch (IOException e) {
                        System.out.println("Couldn't load image" + Paths.get("res/img/" + item + ".png"));
                    }                
                    imageView.setImage(img);
                    setText("      ");
                    setGraphic(imageView);
                }
            }
        });
        listview.setOnMouseEntered(event->{           
            listview.getScene().setCursor(Cursor.HAND);
        });
        listview.setOnMouseExited(event->{
            listview.getScene().setCursor(Cursor.DEFAULT);           
        });
        listview.setOnMouseClicked(event->{
            System.out.println("clicked on " + listview.getSelectionModel().getSelectedItem());
            if(listview.getSelectionModel().getSelectedItem() != null) {
                BoardController.promotePiece(box, FileManagement.generatePiece(staticList.get(listview.getSelectionModel().getSelectedIndex()), color, box.getX(), box.getY()));
                root.getScene().getWindow().hide();
            }
        });
        Image img = null;
        try (InputStream is = Files.newInputStream(Paths.get("res/img/wood.jpg"))) {
            img = new Image(is);
        } catch (IOException e) {
            System.out.println("Couldn't load image" + Paths.get("res/img/wood.png"));
        }
        listview.setBackground(new Background(new BackgroundImage(img, BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));
        listview.setPrefSize(370, 150);
        root.getTop().prefHeight(60);
        root.getTop().prefWidth(370);
        root.setPrefSize(370, 210);
        //root.getChildren().add(listview);
        stage.setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override
            public void handle(WindowEvent event) {
                // Consume the event a show a dialog
                if (!readyToClose) {
                    event.consume();             
                    Alert alert = new Alert(AlertType.INFORMATION, "You must select a piece!");
                    alert.setHeaderText("ERROR!");
                    alert.showAndWait();
                }
            }
        });
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();

    }
    
    private static class Title extends StackPane {
        public Title(final String name) {
            final Rectangle bg = new Rectangle(370, 60);
            bg.setStroke(Color.SADDLEBROWN);
            bg.setStrokeWidth(2);
            bg.setFill(Color.rgb(222,184,135));

            final Text text = new Text(name);
            text.setFill(Color.BLACK);
            text.setFont(Font.font("Terminator Two", FontWeight.SEMI_BOLD, 20));

            setAlignment(Pos.CENTER);
            getChildren().addAll(bg, text);
        }
    }
}
