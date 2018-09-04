package justAnotherChessGame.model;


public class ChessboardModel {
	private final static int BOARD_SIZE = 8;
	private Piece[][] board;
	
	public ChessboardModel(){
		board = new Piece[BOARD_SIZE][BOARD_SIZE];
	}
	
	
	static public ChessboardModel getStartingBoard() {
		//Assumes that a canonical board has a BOARD_SIZE of 8.
		//TODO: either generalize everything or leave this as is
		ChessboardModel board = new ChessboardModel();
		//For each color
		for(int player = 0; player < 2; player++) {
			boolean color = player == 0 ? true : false;
			//Insert pawns
			for(int c = 0; c < BOARD_SIZE; c++) {
				board.addPiece(new Pawn(color, -1, -1), c, color ? 1 : 6);
			}
			//Insert rooks
			board.addPiece(new Rook(color, -1, -1), 0, color ? 0 : 7);
			board.addPiece(new Rook(color, -1, -1), 7, color ? 0 : 7);
			//Insert knights
			board.addPiece(new Knight(color, -1, -1), 1, color ? 0 : 7);
			board.addPiece(new Rook(color, -1, -1), 6, color ? 0 : 7);
			//Insert bishop
			board.addPiece(new Bishop(color, -1, -1), 2, color ? 0 : 7);
			board.addPiece(new Bishop(color, -1, -1), 5, color ? 0 : 7);
			//Insert queen and king
			board.addPiece(new Queen(color, -1, -1), 3, color ? 0 : 7);
			board.addPiece(new King(color, -1, -1), 4, color ? 0 : 7);
		}
		return board;
	}
	
	protected boolean addPiece(Piece p, int x, int y) {
		// If the board is not empty, the piece cannot be added accordingly.
		if(board[x][y] != null) {
			return false;
		}
		
		p.setX(x);
		p.setY(y);
		board[x][y] = p;
		//TODO: maintain position of some pieces, such as Kings and Knights
		return true;
	}
	
	public boolean move(int x1, int y1, int x2, int y2) {
		/*
		 * TODO
		 * Multiples things to be checked:
		 * - there is a piece in x1, y1
		 * - piece in x1, y1 belong to player that has to move now
		 * - move is valid, i.e. piece can perform such move, king is not left in check, it's a legit castling...
		 * If any of the above fails, returns false
		 * Otherwise, returns true, update boards and moves
		 */
		return false;
	}
	
	public Piece getSquare(int x, int y) {
		return board[x][y];
	}
}
