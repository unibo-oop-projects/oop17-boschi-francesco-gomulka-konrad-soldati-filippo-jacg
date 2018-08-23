package justAnotherChessGame.model;



import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Orientation;
import javafx.scene.control.ListView;
import justAnotherChessGame.view.GameView;


public class Game {
    
    private static Game istanza = null;
    private ChessBoard chessboard;
    private int turn;
    private  ListView<String> lista;    
    private  ListView<String> lista2;
    private  ListView<String> lista3;
    
    private Game() {
        super();
        this.chessboard = null;
        this.turn = 0;
        this.lista = null;
    }
    
    public static Game getIstance() {
        //System.out.println(main);
        if(istanza == null) {
            istanza = new Game();
        }
        return istanza;
    }
       
    public void newGame() {
        //chessboard creation
        Game.getIstance().chessboard = new ChessBoard(true);
        Game.getIstance().chessboard.defineStartPositions();
        Game.getIstance().initializeLists();
        //border pane creation wich left and center sector
        GameView.creategameView(Game.getIstance().chessboard, Game.getIstance().lista, Game.getIstance().lista2, Game.getIstance().lista3);    

    }
    
    public static void loadGame(List<Piece>list) {
        List<Piece> loadList = null;
        Game.getIstance().chessboard = new ChessBoard(true);
        Game.getIstance().chessboard.loadPositions(list);
        GameView.creategameView(Game.getIstance().chessboard, Game.getIstance().lista, Game.getIstance().lista2, Game.getIstance().lista3);
    }
    
    private void initializeLists() {
        Game.getIstance().lista = new ListView<String>();
        Game.getIstance().lista2 = new ListView<String>();
        Game.getIstance().lista3 = new ListView<String>();
        //two listview will be horizontal, the other one vertical
        Game.getIstance().lista2.setOrientation(Orientation.HORIZONTAL);
        Game.getIstance().lista3.setOrientation(Orientation.HORIZONTAL);    
        //initialize black catched pieces
        Game.getIstance().lista2.getItems().add("black_tKing");
        Game.getIstance().lista2.getItems().add("black_tQueen");
        Game.getIstance().lista2.getItems().add("black_tBishop");
        Game.getIstance().lista2.getItems().add("black_tKnight");
        Game.getIstance().lista2.getItems().add("black_tRook");
        Game.getIstance().lista2.getItems().add("black_tPawn");
        //initialize white catched pieces
        Game.getIstance().lista3.getItems().add("white_tKing");
        Game.getIstance().lista3.getItems().add("white_tQueen");
        Game.getIstance().lista3.getItems().add("white_tBishop");
        Game.getIstance().lista3.getItems().add("white_tKnight");
        Game.getIstance().lista3.getItems().add("white_tRook");
        Game.getIstance().lista3.getItems().add("white_tPawn");
    }
    
    public List<Piece> saveChessboardState() {
        List<Piece> result = new ArrayList<Piece>();
        Box[][]table = Game.getIstance().chessboard.getTable();
        for(int i = 0; i < 8; i++) {
            for(int j = 0; j < 8; j++) {
                if(table[i][j].hasPiece()) {
                    result.add(table[i][j].getPiece());
                }
            }
        }
        return result;
    }
    
    public void addLog(String s) {
        Game.getIstance().lista.getItems().add(s);
    }
    
    ///getters and setters

    public ChessBoard getChessboard() {
        return chessboard;
    }

    public void setChessboard(ChessBoard chessboard) {
        Game.getIstance().chessboard = chessboard;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(int turn) {
        Game.getIstance().turn = turn;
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
        Game.getIstance().lista = lista;
    }
    
    
}
