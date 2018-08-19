package justAnotherChessGame.model;

import com.sun.glass.ui.MenuBar;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

public class Game {
    ChessBoard chessboard;
    int turn;
    
    public Game(ChessBoard chessboard, int turn) {
        super();
        this.chessboard = chessboard;
        this.turn = turn;
    }
    
    public void newGame() {
        //this.chessboard = new ChessBoard(true);
        BorderPane chessboard = new BorderPane();
        ScreenController.getIstance(new Scene(new BorderPane())).addScreen("ChessBoard", chessboard );
        ScreenController.getIstance(new Scene(new BorderPane())).activate("ChessBoard");
        ScreenController.getIstance(new Scene(new BorderPane())).resizeScreen(800, 800);
    }
    
    public void loadGame() {
        
    }
    
    public void saveGame() {
        
    }
}
