package justAnotherChessGame.model;


import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import justAnotherChessGame.controller.ScreenController;
import justAnotherChessGame.view.GameView;

public class Game {
    private ChessBoard chessboard;
    private int turn;
    private  ListView<String> lista;    
    private  ListView<String> lista2;
    private  ListView<String> lista3;
    
    public Game(ChessBoard chessboard, int turn) {
        super();
        this.chessboard = chessboard;
        this.turn = turn;
        this.lista = null;
    }
    
    public Game() {
        super();
        this.chessboard = null;
        this.turn = 0;
        this.lista = null;
    }
    
    public void newGame() {
        //chessboard creation
        this.chessboard = new ChessBoard(true);
        lista = new ListView<String>();
        lista2 = new ListView<String>();
        lista3 = new ListView<String>();
        //two listview will be horizontal, the other one vertical
        lista2.setOrientation(Orientation.HORIZONTAL);
        lista3.setOrientation(Orientation.HORIZONTAL);      
        //border pane creation wich left and center sector
        BorderPane chess = GameView.creategameView(this.chessboard, this.lista, this.lista2, this.lista3);    
        //adding the scene to the controller and switching to it
        ScreenController.getIstance(new Scene(new BorderPane())).addScreen("ChessBoard", chess );
        ScreenController.getIstance(new Scene(new BorderPane())).activate("ChessBoard");
        this.lista.getItems().add("Merda");
        this.lista2.getItems().add("Merda");
        this.lista3.getItems().add("Merda");
    }
    
    public void loadGame() {
        
    }
    
    public void saveGame() {
        
    }
    
    public void addLog(String s) {
        this.lista.getItems().add(s);
    }
    
    ///getters and setters

    public ChessBoard getChessboard() {
        return chessboard;
    }

    public void setChessboard(ChessBoard chessboard) {
        this.chessboard = chessboard;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }

    public ListView<String> getListaLog() {
        return lista;
    }
    
    public ListView<String> getListaWhite() {
        return lista2;
    }
    
    public ListView<String> getListaBacl() {
        return lista3;
    }

    public void setLista(ListView<String> lista) {
        this.lista = lista;
    }
    
    
}
