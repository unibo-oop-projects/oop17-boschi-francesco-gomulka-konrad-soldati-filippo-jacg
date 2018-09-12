package justAnotherChessGame.model;

import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.view.BoxView;

import java.util.ArrayList;
import java.util.List;

import javafx.util.Pair;


public class movesModel {
    
    /*
    private static final String KING = "King";
    private static final String ROOK = "Rook";
    private static final String QUEEN = "Queen";
    private static final String BISHOP = "Bishop";
    private static final String KNIGHT = "Knight";
    */
    private static final String PAWN = "Pawn";
    
    public static List<BoxView> possibleMoves(BoxView[][] table,BoxView space) {
    	
    	List<BoxView> result = new ArrayList<>();
    	Piece piece;
    	
    	 //for Pieces that move more than 1 base move (Bishop, Rook, Queen)
        int multiMoveCount;
        int stretchedMoveX;
        int stretchedMoveY;
        boolean hasCollided;
        BoxView temp;
        MoveInfo possiblemove;
        
    	if(space == null) {
    		return null;
    	}
    	
    	try { 
            piece = table[space.getX()][space.getY()].getPiece(); 
        } catch (NullPointerException e) { 
            return null; 
        }
    	
        multiMoveCount = 1;
        if(piece.usesSingleMove() == false) {
            multiMoveCount = 8;
        }
    	
        //runs all the possible moves of the piece
        MoveLoop:
    	for(final Moves m : piece.getMoves()){
    		hasCollided = false;
            
             for(int i = 1; i <= multiMoveCount; i++)
             {
                     if(hasCollided) {
                    	 break;
                     }
                     
                     //calculate the move length
                     stretchedMoveX = m.getX() * i;
                     stretchedMoveY = m.getY() * i;
                     
                     //try to get the space
                     try {
                    	 temp = table[space.getX() + stretchedMoveX][space.getY() + stretchedMoveY];
                    	 
                    	 //if in the new space there's a piece
                    	 if(temp.hasPiece()) {
                    		 hasCollided = true;
                    		 //and its of the same color break
                    		 if(temp.getPiece().getColor() == space.getPiece().getColor()) {
                    			 break;
                    		 }
                    		 else {
                    			 //otherwise check if the pawn can eat it or directly add to the possible moves
                    			 if(piece.getName().equals(PAWN)){
                        			 if(pawnReachable(possiblemove = new MoveInfo(space.getX(),space.getY(),temp.getX(),temp.getY()))){                        				 
                        				 if(SimulateMove(table,possiblemove)) {
                        					 result.add(temp);
                        				 }
                        			 }
                        			 else {
                        				 if(piece.getMoved())
                        					 break;
                        				 else
                        					 break MoveLoop;
                        			 }
                        		 }
                    			 else {
                    				 possiblemove = new MoveInfo(space.getX(),space.getY(),temp.getX(),temp.getY());
                    				 if(SimulateMove(table,possiblemove)) {
                    					 result.add(temp);
                    				 }
                    			 }
                    		 }
                    	 }
                    	 //if there's not, it's reachable
                    	 else {
                    		 possiblemove = new MoveInfo(space.getX(),space.getY(),temp.getX(),temp.getY());
                    		 
                        	 if(piece.getName().equals(PAWN)){
                                 //since the pawn can't eat it can't move diagonally
                                 if(!pawnReachable(possiblemove)){
                                	 if(SimulateMove(table,possiblemove)) {
                    					 result.add(temp);
                    				 }
                                 }
                             }
                             else {
                            	 if(SimulateMove(table,possiblemove)) {
                					 result.add(temp);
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
    	
    	return result;
    	
    }  
    
    public static void Move(BoxView[][] table, MoveInfo move)
    {
    	BoxView oldb;
        BoxView newb;
        
        // Check for null move
        if (move == null) { 
            return; 
        }
        
        // Check if oldSpace in range
        try { 
            oldb = table[move.getOldX()][move.getOldY()]; 
        } catch (NullPointerException e) { 
            return; 
        }

        // Check if newSpace in range
        try {
            newb = table[move.getNewX()][move.getNewY()]; 
        } catch (NullPointerException e) { 
            return; 
        }

        // Check if oldSpace is empty
        if (!oldb.hasPiece()) { 
            return; 
        }
        
        newb.drawPiece(oldb.getPiece());
        oldb.drawPiece(null);
        //Update the log list
        BoardController.addLog(newb.getPiece(), new Pair<Integer, Integer>(move.getOldX(), move.getOldY()));
        newb.getPiece().setMoved(true);
        newb.getPiece().setX(newb.getX());
        newb.getPiece().setY(newb.getY());
        return;
    }
    
    //simulate the move locally to check the king
    private static boolean SimulateMove(BoxView[][] table, MoveInfo move) {
    	BoxView oldb;
        BoxView newb;
        Piece eaten;
        
        // Check for null move
        if (move == null) { 
            return false; 
        }
        
        // Check if oldSpace in range
        try { 
            oldb = table[move.getOldX()][move.getOldY()]; 
        } catch (NullPointerException e) { 
            return false; 
        }

        // Check if newSpace in range
        try {
            newb = table[move.getNewX()][move.getNewY()]; 
        } catch (NullPointerException e) { 
            return false; 
        }

        // Check if oldSpace is empty
        if (!oldb.hasPiece()) { 
            return false; 
        }
        
        eaten = newb.getPiece();        
        newb.drawPiece(oldb.getPiece());
        newb.getPiece().setX(newb.getX());
        newb.getPiece().setY(newb.getY());
        oldb.drawPiece(null);
        
        if(kingCheck(FindKing(table,newb.getPiece().getColor()),table)){
        	oldb.drawPiece(newb.getPiece());
        	oldb.getPiece().setX(oldb.getX());
        	oldb.getPiece().setY(oldb.getY());
        	newb.drawPiece(eaten);            
        	return true;
        }
        
        oldb.drawPiece(newb.getPiece());
    	oldb.getPiece().setX(oldb.getX());
    	oldb.getPiece().setY(oldb.getY());
    	newb.drawPiece(eaten);       
        return false;
        
    }
    
    private static King FindKing(BoxView[][] table,String color) {
    	//checks the whole chessboard looking for the king
    	for (final BoxView[] x: table) {
    	    for (final BoxView y: x) {
    	    	if(y.hasPiece()) {
    	    		if(y.getPiece().toString().equals("King "+ color))
    	    			return (King) y.getPiece();
    	    	}
    	    }
    	}
    	return null;
    }

    private static boolean pawnReachable(MoveInfo move)
    {
    	if(move.getGapX() != 0) {
    		return true;
    	}
    	else {
    		return false;
    	}
    }
    
    protected static boolean onBoard(int x,int y)
    {
    	if(x<8 && x>=0 && y<8 && y>=0)
    		return true;
    	return false;
    } 
        
    private static boolean kingCheck(King king, BoxView[][] table){
    	//check the king
    	ArrayList<Moves> mosse = new ArrayList<Moves>();
    	int x;
    	int y;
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
    		x=king.getX()+m.getX();
    		y=king.getY()+m.getY();
    		
    		//if its on board and the space is free
    		while(onBoard(x,y) && !table[x][y].hasPiece()){
    			x+=m.getX();
    			y+=m.getY();
    		}
    		
			if(onBoard(x,y)){
				//if the piece in next position can eat the king false
				if(table[x][y].hasPiece() && table[x][y].getPiece().color != king.color && table[x][y].getPiece().canMoveTo(king.getX(), king.getY())) {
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
    		x=king.getX()+m.getX();
    		y=king.getY()+m.getY();
			if(onBoard(x,y)){
				if(table[x][y].hasPiece() && table[x][y].getPiece().color != king.color && table[x][y].getPiece().getName() == "Knight") {
					return false;
				}
			}	
    	}
    	return true;
    }
}
