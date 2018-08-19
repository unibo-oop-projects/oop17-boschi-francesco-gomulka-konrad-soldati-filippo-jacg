package justAnotherChessGame.controller;



import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;

public class BoardController {
    AnchorPane rootPane;
    GridPane chessboard;
    Button yolo;
    
    @FXML
    private void buttonClicked(MouseEvent event) {                
        Button btn = (Button) event.getSource();
        String nome = btn.getId();
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(nome);
        alert.setHeaderText(null);
        alert.setContentText(nome);
        alert.showAndWait();
    }
}
