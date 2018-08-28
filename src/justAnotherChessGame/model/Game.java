package justAnotherChessGame.model;

import java.util.ArrayList;
import java.util.List;
import javafx.geometry.Orientation;
import javafx.scene.control.ListView;
import justAnotherChessGame.controller.PieceImgController;
import justAnotherChessGame.view.GameView;


public final class Game {
    
    private static Game istanza;
    private ChessBoard chessboard;
    private int turn;
<<<<<<< Updated upstream
    private  ListView<String> lista;    
    private  ListView<String> lista2;
    private  ListView<String> lista3;
=======

>>>>>>> Stashed changes
    
    private Game() {
        super();
        this.chessboard = null;
        this.turn = 0;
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
    
    public void loadGame(final List<Piece>list) {
        Game.getIstance().chessboard = new ChessBoard(true);
        Game.getIstance().chessboard.loadPositions(list);
        Game.getIstance().initializeLists();
        GameView.creategameView(Game.getIstance().chessboard, Game.getIstance().lista, Game.getIstance().lista2, Game.getIstance().lista3);
    }
    
    private void initializeLists() {
        Game.getIstance().lista = new ListView<String>();
        Game.getIstance().lista2 = new ListView<String>();
        Game.getIstance().lista3 = new ListView<String>();
        //two listview will be horizontal, the other one vertical
        Game.getIstance().lista2.setOrientation(Orientation.HORIZONTAL);
        Game.getIstance().lista3.setOrientation(Orientation.HORIZONTAL);    
    }
    
    public List<Piece> saveChessboardState() {
        final List<Piece> result = new ArrayList<Piece>();
        final Box[][]table = Game.getIstance().chessboard.getTable();
        for(int i = 0; i < 8; i++) {
            for(int j = 0; j < 8; j++) {
                if(table[i][j].hasPiece()) {
                    result.add(table[i][j].getPiece());
                }
            }
        }
        return result;
    }
    
    public void addLog(final String s) {
        Game.getIstance().lista.getItems().add(s);
    }
    
    public void updateList(Piece p, boolean color) {
    	if(color) {
    		Game.getIstance().lista3.getItems().add(PieceImgController.getTinyImage(p));
    	} else {
    		Game.getIstance().lista2.getItems().add(PieceImgController.getTinyImage(p));
    	}
    }
    
    ///getters and setters

    public ChessBoard getChessboard() {
        return chessboard;
    }

    public void setChessboard(final ChessBoard chessboard) {
        Game.getIstance().chessboard = chessboard;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(final int turn) {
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

    public void setLista(final ListView<String> lista) {
        Game.getIstance().lista = lista;
    }
    
    
}
