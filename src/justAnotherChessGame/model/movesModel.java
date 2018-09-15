package justAnotherChessGame.model;

import justAnotherChessGame.util.Point;
import java.util.ArrayList;
import java.util.List;


public class movesModel {
    
    private static final String KING = "King";
    
    /*
    private static final String ROOK = "Rook";
    private static final String QUEEN = "Queen";
    private static final String BISHOP = "Bishop";
    private static final String KNIGHT = "Knight";
    */
	
    private static final String PAWN = "Pawn";
	
	public static void Initialize(){
		//Game.getIstance().getChesss().setStartingBoard();
	}
	
	public static void Initialize(ChessboardModel saved){
	    //TODO: Restore a previous chessboard
	}
    
    public static List<MoveInfo> possibleMoves(int x,int y) {
    	
    	List<MoveInfo> result = new ArrayList<>();
    	Point p = new Point(x,y);
    	Piece piece;
    	
    	 //for Pieces that move more than 1 base move (Bishop, Rook, Queen)
        int multiMoveCount;
        int stretchedMoveX;
        int stretchedMoveY;
        boolean hasCollided;
        Piece temp;
        MoveInfo possiblemove;
        
    	if(!p.onBoard()) {
    		return null;
    	}
    	
    	try { 
            piece = Game.getIstance().getChesss().getSquare(p);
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
                    	 
                    	 if(!new Point((x + stretchedMoveX),(y + stretchedMoveY)).onBoard()) {
                    		 break;
                    	 }
                    	 
                    	 temp = Game.getIstance().getChesss().getSquare((x + stretchedMoveX),(y + stretchedMoveY));
                    	 
                    	 //if in the new space there's a piece
                    	 if(temp != null) {
                    		 hasCollided = true;
                    		 //and its of the same color break
                    		 if(temp.getColor() == piece.getColor()) {
                    			 break;
                    		 }
                    		 else {
                    			 //otherwise check if the pawn can eat it or directly add to the possible moves
                    			 if(piece.getName().equals(PAWN)){
                        			 if(pawnReachable(possiblemove = new MoveInfo(x,y,temp.getX(),temp.getY()))){                        				 
                        				 if(SimulateMove(possiblemove)) {
                        					 result.add(possiblemove);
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
                    				 possiblemove = new MoveInfo(x,y,temp.getX(),temp.getY());
                    				 if(SimulateMove(possiblemove)) {
                    					 result.add(possiblemove);
                    				 }
                    			 }
                    		 }
                    	 }
                    	 //if there's not, it's reachable
                    	 else {
                    		 possiblemove = new MoveInfo(x,y,x + stretchedMoveX,y + stretchedMoveY);
                    		 
                        	 if(piece.getName().equals(PAWN)){
                                 //since the pawn can't eat it can't move diagonally
                                 if(!pawnReachable(possiblemove)){
                                	 if(SimulateMove(possiblemove)) {
                    					 result.add(possiblemove);
                    				 }
                                 }
                             }
                             else {
                            	 if(SimulateMove(possiblemove)) {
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
    	
        if(piece.getName() == KING){
        	List<MoveInfo> castling = SpecialMoves.checkCastling((King)piece);
        	if(castling != null) {
        		System.out.println("Castling");
        	}
        }        
    	return result;
    	
    }  
    
    public static void Move(MoveInfo move)
    {
    	Game.getIstance().getChesss().Move(move);
    }
    
	//simulate the move locally to check the king
    public static boolean SimulateMove(MoveInfo move) {

        // Check for null move
        if (move == null) { 
            return false; 
        }
        
        Piece[][] localBoard = Game.getIstance().getChesss().getBoard();

        Point oldb = new Point(move.getOldX(),move.getOldY());
        Point newb = new Point(move.getNewX(),move.getNewY());    
        Piece eaten;
        
        // Check if oldSpace in range        
        if(!oldb.onBoard()) {
            return false; 
        }

        // Check if newSpace in range      
        if(!newb.onBoard()) {
            return false; 
        }

        // Check if oldSpace is empty
        if (localBoard[oldb.getX()][oldb.getY()] == null) { 
            return false; 
        }
        
        eaten = localBoard[newb.getX()][newb.getY()];
        if(eaten != null && eaten.getName() == "King" && eaten.getColor() != localBoard[oldb.getX()][oldb.getY()].getColor()) {
        	return true;
        }
        
        localBoard[newb.getX()][newb.getY()] = localBoard[oldb.getX()][oldb.getY()];
        
        localBoard[newb.getX()][newb.getY()].setX(newb.getX());
        localBoard[newb.getX()][newb.getY()].setY(newb.getY());
        localBoard[oldb.getX()][oldb.getY()] = null;
        
        if(kingCheck(localBoard[newb.getX()][newb.getY()].isWhite() ? Game.getIstance().getChesss().getKing(true) : Game.getIstance().getChesss().getKing(false))){
        	localBoard[oldb.getX()][oldb.getY()] = localBoard[newb.getX()][newb.getY()];
        	localBoard[oldb.getX()][oldb.getY()].setX(oldb.getX());
        	localBoard[oldb.getX()][oldb.getY()].setY(oldb.getY());
        	localBoard[newb.getX()][newb.getY()] = eaten;            
        	return true;
        }
        
        localBoard[oldb.getX()][oldb.getY()] = localBoard[newb.getX()][newb.getY()];
    	localBoard[oldb.getX()][oldb.getY()].setX(oldb.getX());
    	localBoard[oldb.getX()][oldb.getY()].setY(oldb.getY());
    	localBoard[newb.getX()][newb.getY()] = eaten;         
        return false;
        
    }    

    //check if the square has a different x
    private static boolean pawnReachable(MoveInfo move)
    {
    	if(move.getGapX() != 0) {
    		return true;
    	}
    	else {
    		return false;
    	}
    }        	   
	
	public static boolean kingCheck(King king){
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
    		p = new Point(king.getX()+m.getX(),king.getY()+m.getY());
    		
    		//if its on board and the space is free
    		while(p.onBoard() && Game.getIstance().getChesss().getSquare(p) == null){
    			p.x+=m.getX();
    			p.y+=m.getY();
    		}
    		
			if(p.onBoard()){
				//if the piece in next position can eat the king false
				if(Game.getIstance().getChesss().getSquare(p) != null && Game.getIstance().getChesss().getSquare(p).color != king.color && Game.getIstance().getChesss().getSquare(p).canMoveTo(king.getX(), king.getY())) {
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
    		p = new Point(king.getX()+m.getX(),king.getY()+m.getY());
			if(p.onBoard()){
				if(Game.getIstance().getChesss().getSquare(p) != null && Game.getIstance().getChesss().getSquare(p).color != king.color && Game.getIstance().getChesss().getSquare(p).getName() == "Knight") {
					return false;
				}
			}	
    	}
    	return true;
    }
}
