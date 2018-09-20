package justAnotherChessGame.view;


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
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.model.*;
import justAnotherChessGame.util.FileManagement;
import justAnotherChessGame.util.ImageGenerator;

public class PiecePromotionView {
    private static boolean readyToClose = false;
    private static Class<? extends Piece> returnValue;
    public static Class<? extends Piece> showPromotionView(boolean color) {
        final List<String>staticList = Arrays.asList("Queen", "Bishop", "Knight", "Rook");
        final Stage stage = new Stage();
        final BorderPane root = new BorderPane();
        final Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.sizeToScene();
        stage.setResizable(false);       
        ImageGenerator.IconGenerator(stage, "Icon.png");
        stage.setTitle("PAWN PROMOTION");
        root.getStylesheets().add("justAnotherChessGame/view/style.css");
        root.setTop(new Title("Promote your pawn"));
        List<String> list;
        final ListView<String> listview = new ListView<String>();
        root.setCenter(listview);
        listview.setOrientation(Orientation.HORIZONTAL);
        if (color) {
        	color = true;
        	list = Arrays.asList("white_tQueen", "white_tRook", "white_tKnight", "white_tBishop");
        } else {
            color = false;
            list = Arrays.asList("black_tQueen", "black_tRook", "black_tKnight", "black_tBishop");
        }
        for (final String s : list) {
            listview.getItems().add(s);
        }
        listview.getStyleClass().add("indList");
        listview.setCellFactory(e -> new ListCell<String>() {
            private ImageView imageView = new ImageView();
            @Override
            public void updateItem(final String item, final boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    imageView = ImageGenerator.generateImage(item + ".png");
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
                //BoardController.promotePiece(FileManagement.generatePiece(staticList.get(listview.getSelectionModel().getSelectedIndex()), color, box.getX(), box.getY()));
                switch(listview.getSelectionModel().getSelectedIndex()) {
	                case 0:{
	                	returnValue = Queen.class;
	                }
	                case 1:{
	                	returnValue = Rook.class;
	                }
	                case 2:{
	                	returnValue = Bishop.class;
	                }
	                case 3:{
	                	returnValue = Knight.class;
	                }
                }
                root.getScene().getWindow().hide();
            }
        });
        Image img = ImageGenerator.generateImage("wood.jpg").getImage();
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
        stage.showAndWait();
        return returnValue;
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
