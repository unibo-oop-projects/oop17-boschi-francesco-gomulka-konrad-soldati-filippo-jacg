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
        GameView.creategameView(this.chessboard, this.lista, this.lista2, this.lista3);    
        this.lista.getItems().add("ehehehe");
      //initialize black catched pieces
        this.lista2.getItems().add("black_tKing");
        this.lista2.getItems().add("black_tQueen");
        this.lista2.getItems().add("black_tBishop");
        this.lista2.getItems().add("black_tKnight");
        this.lista2.getItems().add("black_tRook");
        this.lista2.getItems().add("black_tPawn");
        //initialize white catched pieces
        this.lista3.getItems().add("white_tKing");
        this.lista3.getItems().add("white_tQueen");
        this.lista3.getItems().add("white_tBishop");
        this.lista3.getItems().add("white_tKnight");
        this.lista3.getItems().add("white_tRook");
        this.lista3.getItems().add("white_tPawn");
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
