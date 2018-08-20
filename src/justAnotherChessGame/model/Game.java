package justAnotherChessGame.model;

import com.sun.glass.ui.MenuBar;

import javafx.collections.FXCollections;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.cell.TextFieldListCell;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

public class Game {
    ChessBoard chessboard;
    int turn;
    
    public Game(ChessBoard chessboard, int turn) {
        super();
        this.chessboard = chessboard;
        this.turn = turn;
    }
    
    public Game() {
        super();
        this.chessboard = null;
        this.turn = 0;
    }
    
    public void newGame() {
        //chessboard creation
        this.chessboard = new ChessBoard(true);
        //border pane creation wich left and center sector
        BorderPane chess = new BorderPane();
        StackPane center = new StackPane(this.chessboard);
        StackPane left = new StackPane();
        left.setPrefSize(256, 768);
        chess.setCenter(center);
        chess.setLeft(left);
        chess.setMaxHeight(768);
        chess.setMaxWidth(1024);
        //listview creation. It will be the left panel
        ListView<String> lista = new ListView<>(FXCollections.observableArrayList("Item1", "Item2", "Item3", "Item4"));
        lista.setCellFactory(TextFieldListCell.forListView());
        left.getChildren().add(lista);
        //adding the scene to the controller and switching to it
        ScreenController.getIstance(new Scene(new BorderPane())).resizeScreen(800, 800);
        ScreenController.getIstance(new Scene(new BorderPane())).addScreen("ChessBoard", chess );
        ScreenController.getIstance(new Scene(new BorderPane())).activate("ChessBoard");      
    }
    
    public void loadGame() {
        
    }
    
    public void saveGame() {
        
    }
}
