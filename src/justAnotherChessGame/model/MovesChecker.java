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
        boolean hasCollided;
        Piece temp;
        MoveInfo possiblemove;

        if(!p.onBoard()) {
            return null;
        }

        try { 
            piece = chessboard.getSquare(p);
        } catch (NullPointerException e) { 
            return null; 
        }

        multiMoveCount = 1;
        if(piece.usesSingleMove() == false) {
            multiMoveCount = 8;
        }

        //runs all the possible moves of the piece
        MoveLoop: //TODO: check if this is a proper coding style
            for(final Moves m : piece.getMoves()){
                hasCollided = false;

                for(int i = 1; i <= multiMoveCount; i++){
                    if(hasCollided) {
                        break;
                    }

                    //calculate the move length
                    stretchedMove = Point.mul(new Point(m.getX(), m.getY()), i);

                    //try to get the space
                    try {
                        Point reach = Point.sum(stretchedMove, p);
                        if(!reach.onBoard()) {
                            break;
                        }

                        temp = chessboard.getSquare(reach);

                        //if in the new space there's a piece
                        if(temp != null) {
                            hasCollided = true;
                            //and its of the same color break
                            if(temp.getColor().equals(piece.getColor())) {
                                break;
                            } else {
                                //otherwise check if the pawn can eat it or directly add to the possible moves
                                if(piece instanceof Pawn){
                                    possiblemove = new MoveInfo(p, temp.getPoint());
                                    if(piece.canEatTo(temp.getX(), temp.getY())) {
                                        if(isLegal(chessboard, possiblemove)) {
                                            result.add(possiblemove);
                                        }
                                    } else {
                                        if(piece.getMoved()) {
                                            break;
                                        } else {
                                            break MoveLoop;
                                        }
                                    }
                                } else {
                                    // if there's not, it's reachable
                                    possiblemove = new MoveInfo(p, temp.getPoint());
                                    if(isLegal(chessboard, possiblemove)) {
                                        result.add(possiblemove);
                                    }
                                }
                            }
                        }  else {
                            //there isn't any piece in new square
                            possiblemove = new MoveInfo(p, reach);

                            if(piece instanceof Pawn){
                                //since the pawn can't eat it can't move diagonally
                                if(!piece.canEatTo(reach.getX(),reach.getY())){
                                    if(isLegal(chessboard, possiblemove)) {
                                        result.add(possiblemove);
                                    }
                                }
                            } else {
                                if(isLegal(chessboard, possiblemove)) {
                                    result.add(possiblemove);
                                }
                            }   
                        }
                    }
                    catch(Exception e) {
                        System.out.println(e.getMessage());
                        break;
                    }
                }
            }

        if(piece instanceof King){
            List<MoveInfo> castling = checkCastling(chessboard, (King)piece);
            if(castling != null) {
                System.out.println("Castling");
            }
        }        
        return result;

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


        //TODO: codice veramente brutto, almeno da commentare :(
        localBoard[to.getX()][to.getY()] = localBoard[from.getX()][from.getY()];
        localBoard[to.getX()][to.getY()].setX(to.getX());
        localBoard[to.getX()][to.getY()].setY(to.getY());
        localBoard[from.getX()][from.getY()] = null;

        if(kingCheck(chessboard, localBoard[to.getX()][to.getY()].isWhite() ? chessboard.getKing(true).getPoint() : chessboard.getKing(false).getPoint(), localBoard[to.getX()][to.getY()].isWhite())){
            localBoard[from.getX()][from.getY()] = localBoard[to.getX()][to.getY()];
            localBoard[from.getX()][from.getY()].setX(from.getX());
            localBoard[from.getX()][from.getY()].setY(from.getY());
            localBoard[to.getX()][to.getY()] = eaten;
            return true;
        }

        localBoard[from.getX()][from.getY()] = localBoard[to.getX()][to.getY()];
        localBoard[from.getX()][from.getY()].setX(from.getX());
        localBoard[from.getX()][from.getY()].setY(from.getY());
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
            p = new Point(check.getX()+m.getX(),check.getY()+m.getY());

            //if its on board and the space is free
            while(p.onBoard() && (cb.getSquare(p) == null || p.equals(cb.getKing(color).getPoint()))){
                p.x+=m.getX();
                p.y+=m.getY();
            }

            if(p.onBoard()){
                //if the piece in next position can eat the king false
                if(cb.getSquare(p) != null && cb.getSquare(p).color != color && cb.getSquare(p).canEatTo(check.getX(),check.getY())) {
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
            p = new Point(check.getX()+m.getX(),check.getY()+m.getY());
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
