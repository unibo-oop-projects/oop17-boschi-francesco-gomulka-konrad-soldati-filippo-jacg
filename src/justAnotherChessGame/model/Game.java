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
import justAnotherChessGame.model.movesModel;


public final class Game {
    
    private static Game istance;
    private ChessboardView chessboard;
    private int turn;
    private MovesHistory moves;
    private ChessboardModel chesss;
    private Map<Pair<String,Boolean>, Integer> map = new HashMap<Pair<String,Boolean>, Integer>();
   
    private Game() {
        super();
        System.out.println("Creating new game");
        this.chessboard = new ChessboardView(true);
        this.moves = new MovesHistory();
        chesss = new ChessboardModel();
        BoardController.defineStartPositions(this.chessboard);
        this.chesss.setStartingBoard();   
        this.turn = 0;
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
        //initialize chessboard for model

        //border pane creation wich left and center sector
        GameView.creategameView(Game.getIstance().chessboard);
    }
    
    public void loadGame() {
        System.out.println("Loading game"); 
        GameView.creategameView(Game.getIstance().chessboard);
        //create the view with the loaded chessboard
        //fillMap(list);
        fillGameList();
    }
 
    private void fillGameList(){
        int i;
        for(Pair<String, Boolean> p : map.keySet()) {
            if(p.getKey() == "Rook" || p.getKey() == "Bishop" || p.getKey() == "Knight") {
                i=2;
            } else if(p.getKey() == "Pawn") {
                i = 8;
            } else {
                i = 1;
            } 
            for(; i - map.get(p) > 0; i--) {
                BoardController.addTakenpiece(FileManagement.generatePiece(p.getKey(), p.getValue(), 0, 0));
            }          
        }
    }
    
    
    private void fillMap(final List<Piece>list) {
        boolean color;
        map.put(new Pair<String,Boolean>("King", true), 0);
        map.put(new Pair<String,Boolean>("King", false), 0);
        map.put(new Pair<String,Boolean>("Queen", true), 0);
        map.put(new Pair<String,Boolean>("Queen", false), 0);
        map.put(new Pair<String,Boolean>("Bishop", true), 0);
        map.put(new Pair<String,Boolean>("Bishop", false), 0);
        map.put(new Pair<String,Boolean>("Knight", true), 0);
        map.put(new Pair<String,Boolean>("Knight", false), 0);
        map.put(new Pair<String,Boolean>("Rook", true), 0);
        map.put(new Pair<String,Boolean>("Rook", false), 0);
        map.put(new Pair<String,Boolean>("Pawn", true), 0);
        map.put(new Pair<String,Boolean>("Pawn", false), 0);
        Pair<String, Boolean> pa;
        for(Piece p : list) {
            color = p.getColor().equals("white")?true:false;
            pa = new Pair<String,Boolean>(p.getName(),color);
            map.put(pa, map.get(pa)+ 1);
        }
        
        for(Pair<String, Boolean> p : map.keySet()) {
            System.out.println(p.getKey() + " " + (p).getValue() + "" + map.get(p));
        }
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
        System.out.println("Same saved");
        return result;
    }         

    public int getTurn() {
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
    
    
    public void setTurn(final int turn) {
        Game.getIstance().turn = turn;
    }

    public void setChessboard(ChessboardView chessboard) {
        this.chessboard = chessboard;
    }

    public void setChesss(ChessboardModel chesss) {
        this.chesss = chesss;
    }   
    
    
    
}
