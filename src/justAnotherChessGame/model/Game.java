package justAnotherChessGame.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javafx.util.Pair;
import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.util.FileManagement;
import justAnotherChessGame.view.BoxView;
import justAnotherChessGame.view.ChessboardView;
import justAnotherChessGame.view.GameView;

public final class Game {
    
    private static Game istance;
    private ChessboardView chessboard;
    private boolean turn;
    private MovesHistory moves;
    private ChessboardModel chesss;
    //private Map<Pair<String,Boolean>, Integer> map = new HashMap<Pair<String,Boolean>, Integer>();
    private Map<Piece,Integer> map = new HashMap<Piece,Integer>();
   
    private Game() {
        super();
        this.chessboard = new ChessboardView(true);
        this.moves = new MovesHistory();
        chesss = new ChessboardModel();
        BoardController.defineStartPositions(this.chessboard);
        this.chesss.setStartingBoard();   
        this.turn = true;
    }
    
    public static Game getIstance() {
        //System.out.println(main);
        if(istance == null) {
            istance = new Game();
        }
        return istance;
    }
    
    public static void endGame() {
        Game.istance = null;
    }
       
    public void newGame() {
        //border pane creation wich left and center sector
        GameView.creategameView(Game.getIstance().chessboard);
    }
    
    public void loadGame() {
        System.out.println("Loading game"); 
        GameView.creategameView(Game.getIstance().getChessBoard());
        //create the view with the loaded chessboard
        fillMap();
        fillGameList();
        this.turn = moves.nextColor();
        
    }
    
    private void fillGameList(){
        int i;
        for(Piece p : map.keySet()) {
            if(p.getName().equals("Rook") || p.getName().equals("Knight") || p.getName().equals("Bishop")) {
                i=2;
            } else if(p.getName().equals("Pawn")) {
                i = 8;
            } else {
                i = 1;
            } 
            for(; i - map.get(p) > 0; i--) {
                BoardController.addTakenpiece(p);
            }          
        }
    }
    
    
    private void fillMap() {
        initializeMap();
        for(Piece p : Game.getIstance().getChesss().getPieceOnBoard()) {
            map.put(p, map.get(p)+ 1);
        }
    }
    
    private void initializeMap() {
        map.put(new King(true, 0 , 0), 0);
        map.put(new King(false, 0 , 0), 0);
        map.put(new Queen(true, 0 , 0), 0);
        map.put(new Queen(false, 0 , 0), 0);
        map.put(new Bishop(true, 0 , 0), 0);
        map.put(new Bishop(false, 0 , 0), 0);
        map.put(new Knight(true, 0 , 0), 0);
        map.put(new Knight(false, 0 , 0), 0);
        map.put(new Rook(true, 0 , 0), 0);
        map.put(new Rook(false, 0 , 0), 0);
        map.put(new Pawn(true, 0 , 0), 0);
        map.put(new Pawn(false, 0 , 0), 0);
    }
    
    public List<Piece> saveChessboardState() {
        final List<Piece> result = new ArrayList<Piece>();
        final BoxView[][]table = Game.getIstance().chessboard.getTable();
        for(int i = 0; i < 8; i++) {
            for(int j = 0; j < 8; j++) {
                if(table[i][j].hasPiece()) {
                    result.add(table[i][j].getPiece());
                }
            }
        }
        return result;
    }         

    public boolean getTurn() {
        return turn;
    }

    public MovesHistory getHistory() {
        return moves;
    }
    
    public ChessboardModel getChesss() {
        return this.chesss;
    }
    
    public ChessboardView getChessBoard() {
        return this.chessboard;
    }
    
    
    public void setTurn(final boolean turn) {
        Game.getIstance().turn = turn;
    }

    public void setChessboard(ChessboardView chessboard) {
        this.chessboard = chessboard;
    }

    public void setChesss(ChessboardModel chesss) {
        this.chesss = chesss;
    }   
    
    
    
}
