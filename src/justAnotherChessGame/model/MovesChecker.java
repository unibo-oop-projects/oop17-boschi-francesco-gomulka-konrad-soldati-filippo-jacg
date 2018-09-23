package justAnotherChessGame.model;

import justAnotherChessGame.util.Point;
import java.util.ArrayList;
import java.util.List;


public class MovesChecker {      
    /*
     * Method that given a chessboard and a point on it,
     * returns all possible moves that can be performed
     * by moving the piece located there
     * TODO: check for code quality
     */
    public static List<MoveInfo> possibleMoves(ChessboardModel chessboard, Point p) {

        List<MoveInfo> result = new ArrayList<>();
        Piece piece;
        //for Pieces that move more than 1 base move (Bishop, Rook, Queen)
        int multiMoveCount;
        Point stretchedMove;
        Piece temp;
        MoveInfo move;

        // Check for empty arguments and invalid Point
        if(chessboard == null || p == null || !p.onBoard()) {
            return null;
        }
        piece = chessboard.getSquare(p);
        // Check for empty square
        if(piece == null) {
            return null;
        }
        multiMoveCount = 1;
        if(piece.usesSingleMove() == false) {
            multiMoveCount = 8;
        }

        //runs all the possible moves of the piece
        MoveLoop: //TODO: check if this is a proper coding style
            for(final Moves m : piece.getMoves()){
                for(int i = 1; i <= multiMoveCount; i++){
                    // Calculate the move offset
                    stretchedMove = Point.mul(new Point(m.getX(), m.getY()), i);
                    // Apply move to current point
                    Point reach = Point.sum(stretchedMove, p);
                    // If reach is outside boundaries, no need to check this move further
                    if(!reach.onBoard()) {
                        break;
                    }
                    move = new MoveInfo(p, reach);
                    // The piece occupying reach, if any
                    temp = chessboard.getSquare(reach);
                    // If we meet a Piece a collision
                    if(temp != null) {
                        // If we meet a piece of the same color, we just stop
                        if(temp.getColor() == piece.getColor()) {
                            break;
                        }
                        // If it's a pawn and we are not moving diagonally, we stop
                        if(piece instanceof Pawn && piece.canEatTo(reach) == false) {
                            // TODO: why just don't stretch move_up/down by a factor of 2?
                            // WHen moving vertically and we have a collision, we need to avoid the next check
                            if(m.getX() == 0) {
                                break MoveLoop;
                            }
                            break;
                        }
                        // We add the move only if legal
                        if(isLegal(chessboard, move)) {
                            result.add(move);
                        }
                        // As we had a collision, we break
                        break;
                    } else {
                        // If we're moving a Pawn, we need to make sure it's allowed not to eat there
                        if(piece instanceof Pawn && piece.canEatTo(reach)){
                            break;
                        }
                        // We add move if legal
                        if(isLegal(chessboard, move)) {
                            result.add(move);
                        }
                    }
                }
            }
        
        MoveInfo last = chessboard.getLast();
        if(last != null && checkEnPassant(last,p)) {
            result.add(new MoveInfo(new Point(p), new Point(last.getTo().getX(), piece.isWhite() ? last.getTo().getY()+1 : last.getTo().getY()-1)));
        }
        
        if(piece instanceof King){
            List<MoveInfo> castling = checkCastling(chessboard, (King)piece);
            if(castling != null) {
                System.out.println("Castling");
            }
        }        
        return result;

    }
    
    //if an opponent pawn just moved by 2 squares and now has column = your pawn column + or - 1, and row = your pawn row return true
    public static boolean checkEnPassant(MoveInfo last, Point p) {
        if(!last.getEnPassant() || p.getY() != last.getTo().getY() || (p.getX() != last.getTo().getX()+1 && p.getX() != last.getTo().getX()-1)) {
            return false;
        }
        return true;
    }

    //simulate the move locally to check the king
    public static boolean isLegal(ChessboardModel chessboard, MoveInfo move) {

        // Check for null move
        if (move == null) { 
            return false; 
        }

        Piece[][] localBoard = chessboard.getBoard();

        Point from = move.getFrom();
        Point to = move.getTo();    
        Piece eaten;

        // Check if oldSpace in range        
        if(!from.onBoard()) {
            return false; 
        }

        // Check if newSpace in range      
        if(!to.onBoard()) {
            return false; 
        }

        // Check if oldSpace is empty
        if (localBoard[from.getX()][from.getY()] == null) { 
            return false; 
        }

        eaten = localBoard[to.getX()][to.getY()];
        if(eaten != null && eaten instanceof King && !eaten.getColor().equals(localBoard[from.getX()][from.getY()].getColor())) {
            return true;
        }

        Piece p = localBoard[from.getX()][from.getY()];
        //TODO: codice veramente brutto, almeno da commentare :(
        localBoard[to.getX()][to.getY()] = p;
        p.setPoint(to);
        localBoard[from.getX()][from.getY()] = null;

        if(kingCheck(chessboard, localBoard[to.getX()][to.getY()].isWhite() ? chessboard.getKing(true).getPoint() : chessboard.getKing(false).getPoint(), localBoard[to.getX()][to.getY()].isWhite())){
            //revert move
            localBoard[from.getX()][from.getY()] = p;
            p.setPoint(from);
            localBoard[to.getX()][to.getY()] = eaten;
            return true;
        }

        localBoard[from.getX()][from.getY()] = p;
        p.setPoint(from);
        localBoard[to.getX()][to.getY()] = eaten;         
        return false;

    }    

    public static boolean kingCheck(ChessboardModel cb, Point check, boolean color){
        //check the king
        ArrayList<Moves> mosse = new ArrayList<Moves>();
        Point p;
        //normal pieces
        mosse.add(Moves.UP);
        mosse.add(Moves.DOWN);
        mosse.add(Moves.LEFT);
        mosse.add(Moves.RIGHT);
        mosse.add(Moves.UP_LEFT);
        mosse.add(Moves.UP_RIGHT);
        mosse.add(Moves.DOWN_LEFT);
        mosse.add(Moves.DOWN_RIGHT);

        //for each move in the moves list
        for(final Moves m : mosse){
            p = Point.sum(check, new Point(m.getX(), m.getY()));

            //if its on board and the space is free
            while(p.onBoard() && (cb.getSquare(p) == null || p.equals(cb.getKing(color).getPoint()))){
                p = Point.sum(p, new Point(m.getX(), m.getY()));
            }

            if(p.onBoard()){
                //if the piece in next position can eat the king false
                if(cb.getSquare(p) != null && cb.getSquare(p).color != color && cb.getSquare(p).canEatTo(check)) {
                    return false;
                }
            } 		
        }
        //knight
        mosse.clear();
        mosse.add(Moves.KNIGHT_UPL);
        mosse.add(Moves.KNIGHT_UPR);
        mosse.add(Moves.KNIGHT_LEFTU);
        mosse.add(Moves.KNIGHT_LEFTD);
        mosse.add(Moves.KNIGHT_RIGHTU);
        mosse.add(Moves.KNIGHT_RIGHTD);
        mosse.add(Moves.KNIGHT_DOWNL);
        mosse.add(Moves.KNIGHT_DOWNR);

        for(final Moves m : mosse){
            p = Point.sum(check, new Point(m.getX(), m.getY()));
            if(p.onBoard()){
                if(cb.getSquare(p) != null && cb.getSquare(p).color != color && cb.getSquare(p) instanceof Knight) {
                    return false;
                }
            }	
        }
        return true;
    }

    //TODO: fix the use of coordinates
    public static List<MoveInfo> checkCastling(ChessboardModel chessboard, King king){
        //TODO: uncomment and refactor...
        return null;
        /*
			if(king.getMoved() || !MovesChecker.kingCheck(chessboard,king.getPoint(),king.isWhite())) {
				return null;
			}		

			List<MoveInfo> result = new ArrayList<>();
			for(int i = 1;i <= 3;i++){
				if(i>=3){
					if(chessboard.getSquare(new Point(king.getX()+3, king.getY())) instanceof Rook && chessboard.getSquare(new Point(king.getX()+3, king.getY())).isWhite() == king.isWhite() && !chessboard.getSquare(new Point(king.getX()+3, king.getY())).getMoved()) {
						result.add(new MoveInfo(new Point(king.getX(),king.getY()), new Point(king.getX()+2,king.getY())));
						result.add(new MoveInfo(new Point(king.getX()+3,king.getY()), new Point(king.getX()+1,king.getY())));
					}				
				}	
				//if the space isn't empty break
				else if(chessboard.getSquare(new Point(king.getX()+i, king.getY())) != null) {
					break;
				}
				//either if the king goes under check trough that space
				else if(!MovesChecker.kingCheck(chessboard, new Point(king.getX()+i,king.getY()),king.isWhite())){
					break;
				}
			}
			for(int i = -1;i >= -4;i--){
				if(i<=-4){
					if(chessboard.getSquare(new Point(king.getX()-4, king.getY())) instanceof Rook && chessboard.getSquare(new Point(king.getX()-4, king.getY())).isWhite() == king.isWhite() && !chessboard.getSquare(new Point(king.getX()-4, king.getY())).getMoved()) {
						result.add(new MoveInfo(new Point(king.getX(),king.getY()), new Point(king.getX()-2,king.getY())));
						result.add(new MoveInfo(new Point(king.getX()-4,king.getY()), new Point(king.getX()-1,king.getY())));
					}
				}
				else if(chessboard.getSquare(new Point(king.getX()+i, king.getY())) != null) {
					break;
				}
				//TODO: should use something like MovesChecker.isChecked(board, color)
				else if(!MovesChecker.kingCheck(chessboard, new Point(king.getX()+i,king.getY()),king.isWhite())){
					break;
				}
			}

			if(result.size() > 0) {
				return result;
			}
			return null;
         */
    }		

    public static boolean willPromote(Piece p, Point point) {
        // Only pawns promote
        if(p instanceof Pawn == false) {
            System.out.println("no promotion buddy");
            return false;
        }
        System.out.println((p.isWhite() && point.getY() == 7) || (p.isWhite() == false && point.getY() == 0));
        return (p.isWhite() && point.getY() == 7) || (p.isWhite() == false && point.getY() == 0);
    }
}
