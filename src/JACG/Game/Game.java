package JACG.Game;

import JACG.board.ChessBoard;

public class Game {
    ChessBoard chessboard;
    int turn;
    
    public Game(ChessBoard chessboard, int turn) {
        super();
        this.chessboard = chessboard;
        this.turn = turn;
    }
    
    public void newGame() {
        this.chessboard = new ChessBoard(true);
    }
    
    public void loadGame() {
        
    }
    
    public void saveGame() {
        
    }
}
