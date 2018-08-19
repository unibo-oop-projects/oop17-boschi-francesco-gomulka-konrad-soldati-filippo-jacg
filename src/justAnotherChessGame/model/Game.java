package justAnotherChessGame.model;

import com.sun.glass.ui.MenuBar;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
        this.chessboard = new ChessBoard(true);
        BorderPane chess = new BorderPane();
        StackPane center = new StackPane(this.chessboard);
        StackPane left = new StackPane();
        left.setPrefSize(256, 768);
        chess.setCenter(center);
        chess.setLeft(left);
        chess.setMaxHeight(768);
        chess.setMaxWidth(1024);
        ScreenController.getIstance(new Scene(new BorderPane())).resizeScreen(800, 800);
        ScreenController.getIstance(new Scene(new BorderPane())).addScreen("ChessBoard", chess );
        ScreenController.getIstance(new Scene(new BorderPane())).activate("ChessBoard");      
    }
    
    public void loadGame() {
        
    }
    
    public void saveGame() {
        
    }
}
