package justAnotherChessGame.model;

import java.util.ArrayList;
import java.util.List;
import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.view.BoxView;
import justAnotherChessGame.view.ChessboardView;
import justAnotherChessGame.view.GameView;


public final class Game {
    
    private static Game istanza;
    private ChessboardView chessboard;
    private int turn;
   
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
        Game.getIstance().chessboard = new ChessboardView(true);
        BoardController.defineStartPositions(Game.getIstance().chessboard);
        //border pane creation wich left and center sector
        GameView.creategameView(Game.getIstance().chessboard);    
    }
    
    public void loadGame(final List<Piece>list) {
        Game.getIstance().chessboard = new ChessboardView(true);
        BoardController.loadPositions(list, Game.getIstance().chessboard);
        GameView.creategameView(Game.getIstance().chessboard);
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

    public void setTurn(final int turn) {
        Game.getIstance().turn = turn;
    }   
    
}
