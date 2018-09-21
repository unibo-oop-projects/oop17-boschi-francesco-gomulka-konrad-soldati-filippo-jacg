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
    	System.out.println("MovesChecker: richieste mosse di " + p);
    	 //for Pieces that move more than 1 base move (Bishop, Rook, Queen)
        int multiMoveCount;
        Point stretchedMove;
        boolean hasCollided;
        Piece temp;
        MoveInfo possiblemove;
        
    	if(!p.onBoard()) {
        	System.out.println("MovesChecker: il punto non è sulla board");
    		return null;
    	}
    	
    	try { 
            piece = chessboard.getSquare(p);
        	System.out.println("MovesChecker: trovato un " + piece);
        } catch (NullPointerException e) {
        	System.out.println("MovesChecker: non ci sono pezzi in " + p);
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
        	System.out.println("MovesChecker: proviamo la mossa " + m);

            
             for(int i = 1; i <= multiMoveCount; i++){
                     if(hasCollided) {
                     	System.out.println("MovesChecker: fine per collisione");
                    	 break;
                     }
                     
                     //calculate the move length
                     stretchedMove = Point.mul(new Point(m.getX(), m.getY()), i);
                 	System.out.println("MovesChecker: lunghezza " + stretchedMove);

                     //try to get the space
                     try {
                    	 Point reach = Point.sum(stretchedMove, p);
                     	 System.out.println("MovesChecker: il pezzo finirebbe in " + reach);

                    	 if(!reach.onBoard()) {
                    		 System.out.println("MovesChecker: reach fuori dalla board");
                    		 break;
                    	 }
                    	 
                    	 temp = chessboard.getSquare(reach);
                     	System.out.println("MovesChecker: in reach c'era " + temp);

                    	 //if in the new space there's a piece
                    	 if(temp != null) {

                    		 hasCollided = true;
                	    	System.out.println("MovesChecker: collisione!");

                    		 //and its of the same color break
                    		 if(temp.getColor() == piece.getColor()) {
                		    	System.out.println("MovesChecker: collisione con amico, niente da fare");
                    			 break;
                    		 } else {
                		    	System.out.println("MovesChecker: collisione con nemico!");

                    			 //otherwise check if the pawn can eat it or directly add to the possible moves
                    			 if(piece instanceof Pawn){
                    				 System.out.println("MovesChecker: sono un pedone");
                    				 possiblemove = new MoveInfo(p, temp.getPoint());
                        			 if(piece.canEatTo(reach)) {
                    			    	System.out.println("MovesChecker: posso mangiare qui");
                        				 if(isLegal(chessboard, possiblemove)) {
                    				    	System.out.println("MovesChecker: mangiare è legale");
                        					 result.add(possiblemove);
                        				 }
                        				 else {
                    				    	System.out.println("MovesChecker: mangiare è illegale");
                        				 }
                        			 } else {
                    			    	System.out.println("MovesChecker: non posso mangiare qui");
                        				 if(piece.getMoved()) {
                    				    	System.out.println("MovesChecker: mi ero già mosso, minibreak");
                        					 break;
                        				 } else {
                    				    	System.out.println("MovesChecker: non mi sono mai mosso, superbreak");
                        					 break MoveLoop;
                        				 }
                        			 }
                    			 } else {
                    				 // if there's not, it's reachable
                    				 possiblemove = new MoveInfo(p, temp.getPoint());
                			    	System.out.println("MovesChecker: non sono un pedone");
                			    	
                    				 if(isLegal(chessboard, possiblemove)) {
                    					 result.add(possiblemove);
                    					 System.out.println("MovesChecker: mossa legale");
                    				 }
                    				 else {
                    					 System.out.println("MovesChecker: mossa illegale");
                    				 }
                    			 }
                    		 }
                    	 }  else {
                    		 //there isn't any piece in new square
                    		 possiblemove = new MoveInfo(p, reach);
                	    	System.out.println("MovesChecker: cella libera");

                        	 if(piece instanceof Pawn){
                    	    	System.out.println("MovesChecker: sono un pedone");

                                 //since the pawn can't eat it can't move diagonally
                                  if(!piece.canEatTo(reach)){
                                  	System.out.println("MovesChecker: non posso mangiare, quindi ok");
                                	 if(isLegal(chessboard, possiblemove)) {
                            	    	System.out.println("MovesChecker: legale");
                    					 result.add(possiblemove);
                    				 }
                                	 else {
                            	    	System.out.println("MovesChecker: illegale");
                                	 }
                                 }
                                  else {
                                  	System.out.println("MovesChecker: diagonale, no bono");
                                  }
                             } else {
                             	System.out.println("MovesChecker: pezzo qualsiasi, check legale/illegale = boring");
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
        
        Piece p = localBoard[from.getX()][from.getY()];
        //TODO: codice veramente brutto, almeno da commentare :(
        System.out.println("move da " + from + " a " + to);
        localBoard[to.getX()][to.getY()] = p;
        p.setPoint(to);
        localBoard[from.getX()][from.getY()] = null;

        System.out.println("ora in to si trova " + localBoard[to.getX()][to.getY()]);
        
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
