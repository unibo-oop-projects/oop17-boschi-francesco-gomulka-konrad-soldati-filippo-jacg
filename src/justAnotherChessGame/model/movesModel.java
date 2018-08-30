package justAnotherChessGame.model;

import justAnotherChessGame.view.BoxView;
import justAnotherChessGame.view.ChessboardView;

import java.util.ArrayList;
import java.util.List;

public class movesModel {
    
    private static final String KING = "King";
    private static final String ROOK = "Rook";
    private static final String QUEEN = "Queen";
    private static final String BISHOP = "Bishop";
    private static final String KNIGHT = "Knight";
    private static final String PAWN = "Pawn";
    
    public static List<BoxView> possibleMoves(BoxView[][] bView,BoxView space) {
    	
    	BoxView[][] table = LocalCopy(bView);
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
                        				 table = LocalCopy(bView);
                            			 break;
                        			 }
                        			 else {
                        				 break;
                        			 }
                        		 }
                    			 else {
                    				 possiblemove = new MoveInfo(space.getX(),space.getY(),temp.getX(),temp.getY());
                    				 if(SimulateMove(table,possiblemove)) {
                    					 result.add(temp);
                    				 }
                    				 table = LocalCopy(bView);
                        			 break;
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
                    				 table = LocalCopy(bView);
                                     break;
                                 }
                             }
                             else {
                            	 if(SimulateMove(table,possiblemove)) {
                					 result.add(temp);
                				 }
                				 table = LocalCopy(bView);
                                 break;
                             }   
                    	 }
                     }
                     catch(Exception e) {
                    	 break;
                     }
             }
    	}
    	
    	return result;
    	
    }
    
    private static BoxView[][] LocalCopy(BoxView[][] table)
    {
    	if(table == null) {
    		return null;
    	}
    	
    	ChessboardView Chess_Copy = new ChessboardView(true);
    	
    	for (final BoxView[] x: table) {
    	    for (final BoxView y: x) {
    	    	if(y.hasPiece()) {
    	    		switch(y.getPiece().getName())
    	    		{
    	    			case "Knight":
    	    				Chess_Copy.addPiece(y.getX(), y.getY(),new Knight(y.getPiece().isWhite(),y.getPiece().getX(),y.getPiece().getY()));
    	    				break;
    	    			case "King":
    	    				Chess_Copy.addPiece(y.getX(), y.getY(),new King(y.getPiece().isWhite(),y.getPiece().getX(),y.getPiece().getY()));
    	    				break;
    	    			case "Queen":
    	    				Chess_Copy.addPiece(y.getX(), y.getY(),new Queen(y.getPiece().isWhite(),y.getPiece().getX(),y.getPiece().getY()));
    	    				break;
    	    			case "Pawn":
    	    				Chess_Copy.addPiece(y.getX(), y.getY(),new Pawn(y.getPiece().isWhite(),y.getPiece().getX(),y.getPiece().getY()));
    	    				break;
    	    			case "Rook":
    	    				Chess_Copy.addPiece(y.getX(), y.getY(),new Rook(y.getPiece().isWhite(),y.getPiece().getX(),y.getPiece().getY()));
    	    				break;
    	    			case "Bishop":
    	    				Chess_Copy.addPiece(y.getX(), y.getY(),new Bishop(y.getPiece().isWhite(),y.getPiece().getX(),y.getPiece().getY()));
    	    				break;
    	    			default:
    	    				break;
    	    			
    	    		}
    	    	}
    	    }
    	}
    	
    	return Chess_Copy.getTable();
    }
    
    //simulate the move locally to check the king
    private static boolean SimulateMove(BoxView[][] table, MoveInfo move) {
    	BoxView oldb;
        BoxView newb;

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
        
        newb.drawPiece(oldb.getPiece());
        oldb.drawPiece(null);
        
        return kingCheck(FindKing(table,newb.getPiece().getColor()),table);
        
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

    /* DEPRECATED
    public boolean ValidateMove(BoxView[][] table,MoveInfo move){
        
        BoxView oldb;
        BoxView newb;
        Piece piece;
        Moves[] movelist;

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
        
        piece = oldb.getPiece();
        movelist = piece.getMoves();
        
        //for Pieces that move more than 1 base move (Bishop, Rook, Queen)
        int multiMoveCount;
        int stretchedMoveX;
        int stretchedMoveY;
        boolean hasCollided;
        boolean isReachable = false;
        BoxView temp;
        
        multiMoveCount = 1;
        if(piece.usesSingleMove() == false) {
            multiMoveCount = 8;
        }
        
        for(final Moves m : movelist){
                hasCollided = false;
                
                if(isReachable) {
                	break;
                }
                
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
                        	 temp = table[move.getOldX() + stretchedMoveX][move.getOldY() + stretchedMoveY];
                        	 
                        	 if(temp.hasPiece()) {
                        		 hasCollided = true;
                        		 if(temp.getPiece().getColor() == oldb.getPiece().getColor()) {
                        			 break;
                        		 }
                        		 else if(temp.getX() == newb.getX() && temp.getY() == newb.getY()) {
                        			 if(piece.getName().equals(PAWN)){
                            			 isReachable = pawnReachable(move);
                            			 break;
                            		 }
                        			 else {
	                        			 isReachable = true;
	                        			 break;
                        			 }
                        		 }
                        	 }
                        	 else {
                        		 if(temp.getX() == newb.getX() && temp.getY() == newb.getY()) {
                        			 isReachable = true;
                        			 break;
                        		 }
                        	 }
                         }
                         catch(Exception e) {
                        	 break;
                         }
                 }
        }
        
        if(!isReachable)
        	return false;
        
        //simulate move to check king
        newb.drawPiece(oldb.getPiece());
        oldb.drawPiece(null);
        
        return kingCheck(FindKing(table,newb.getPiece().getColor()),table);
    }
    */
    
    private static boolean pawnReachable(MoveInfo move)
    {
    	if(move.getGapX() != 0) {
    		return true;
    	}
    	else {
    		return false;
    	}
    }
        
    private static boolean kingCheck(King king, BoxView[][] table){
        final int kingx = king.getX();
        final int kingy = king.getY();

        int checkx;
        int checky;
        String oppositecolor;
        
        //check until first collision
        boolean collided = false;
        //check the first adjacent box
        boolean first = true;
        
        //opponent color
        if(king.isWhite()) {
            oppositecolor = "black";
        }
        else {
            oppositecolor = "white";
        }
        
        //position of checked coordinate
        checkx = kingx;
        checky = kingy + 1;
        
        //check straight down x
        while(!collided && checky <= 7){
            if(table[checkx][checky].hasPiece()){
                collided = true;
                if(first){
                        if(table[checkx][checky].getPiece().toString().equals(movesModel.KING + " " + oppositecolor)) {
                            return false; 
                        }
                        first = false;
                }
                //if the first piece encountered vertically is either a rook or a queen the king is under check
                if(table[checkx][checky].getPiece().toString().equals(movesModel.ROOK + " " + oppositecolor) || table[checkx][checky].getPiece().toString().equals(movesModel.QUEEN + " " + oppositecolor)) {
                        return false; 
                }
                break;
            }
            ++checky;
        }
        
        collided=false;
        first = true;
        checkx = kingx;
        checky = kingy-1;
        
        //check straight up x
        while(!collided && checky >= 0){
            if(table[checkx][checky].hasPiece()){
                collided = true;
                if(first){
                        if(table[checkx][checky].getPiece().toString().equals(movesModel.KING + " " + oppositecolor)) {
                            return false; 
                        }
                        first = false;
                }
                //if the first piece encountered vertically is either a rook or a queen the king is under check
                if(table[checkx][checky].getPiece().toString().equals(movesModel.ROOK + " " + oppositecolor) || table[checkx][checky].getPiece().toString().equals(movesModel.QUEEN  + " " + oppositecolor)) {
                        return false; 
                }
                break;
            }
            --checky;
        }
        
        collided=false;
        first = true;
        checkx = kingx+1;
        checky = kingy;
        
        //check straight right x
        while(!collided && checkx <= 7){
            if(table[checkx][checky].hasPiece()){
                collided = true;
                if(first){
                        if(table[checkx][checky].getPiece().toString().equals(movesModel.KING + " " + oppositecolor)) {
                            return false; 
                        }
                        first = false;
                }
                //if the first piece encountered horizontally is either a rook or a queen the king is under check
                if(table[checkx][checky].getPiece().toString().equals(movesModel.ROOK + " " + oppositecolor) || table[checkx][checky].getPiece().toString().equals(movesModel.QUEEN + " " + oppositecolor)) {
                        return false; 
                }
                break;
            }
            ++checkx;
        }
        
        collided=false;
        first = true;
        checkx = kingx-1;
        checky = kingy;    
        //check straight left x
        while(!collided && checkx >= 0){
            if(table[checkx][checky].hasPiece()){
                if(first){
                        if(table[checkx][checky].getPiece().toString().equals(movesModel.KING + " " + oppositecolor)) {
                            return false; 
                        }
                        first = false;
                }
                collided = true;
                //if the first piece encountered horizontally is either a rook or a queen the king is under check
                if(table[checkx][checky].getPiece().toString().equals(movesModel.ROOK + " " + oppositecolor) || table[checkx][checky].getPiece().toString().equals(movesModel.QUEEN + " " + oppositecolor)) {
                        return false; 
                }
                break;
            }
            --checkx;
        }
        
        collided=false;
        first = true;
        checkx = kingx+1;
        checky = kingy+1;
        
        //check straight up-right
        while(!collided && checkx <= 7 && checky <= 7 ){
            if(table[checkx][checky].hasPiece()){
                collided = true;
                if(first){
                        //since for the current player the chessboard will always be down-up we can check if the enemy pawns are up-right and up-left only
                        if(table[checkx][checky].getPiece().toString().equals(movesModel.KING + " " + oppositecolor) || table[checkx][checky].getPiece().toString().equals(movesModel.PAWN + " " + oppositecolor)) {
                            return false;
                        }
                        first = false;
                }
                //if the first piece encountered vertically is either a rook or a queen the king is under check
                if(table[checkx][checky].getPiece().toString().equals(movesModel.BISHOP + " " + oppositecolor) || table[checkx][checky].getPiece().toString().equals(movesModel.QUEEN + " " + oppositecolor)) {
                        return false; 
                }
                break;
            }
            ++checkx;
            ++checky;
        }
        
        collided=false;
        first = true;
        checkx = kingx-1;
        checky = kingy+1;
        
        //check straight up-left
        while(!collided && checkx >= 0 && checky <= 7 ){
            if(table[checkx][checky].hasPiece()){
                collided = true;
                if(first){
                        //since for the current player the chessboard will always be down-up we can check if the enemy pawns are up-right and up-left only
                        if(table[checkx][checky].getPiece().toString().equals(movesModel.KING + " " + oppositecolor) || table[checkx][checky].getPiece().toString().equals(movesModel.PAWN + " " + oppositecolor)) {
                            return false;
                        }
                        first = false;
                }
                //if the first piece encountered vertically is either a rook or a queen the king is under check
                if(table[checkx][checky].getPiece().toString().equals(movesModel.BISHOP + " " + oppositecolor) || table[checkx][checky].getPiece().toString().equals(movesModel.QUEEN + " " + oppositecolor)) {
                        return false; 
                }
                break;
            }
            --checkx;
            ++checky;
        }
        
        collided=false;
        first = true;
        checkx = kingx+1;
        checky = kingy-1;
        
        //check straight down-right
        while(!collided && checkx <= 7 && checky >= 0 ) {
            if(table[checkx][checky].hasPiece()){
                    collided = true;
                    if(first){
                        if(table[checkx][checky].getPiece().toString().equals(movesModel.KING + " " + oppositecolor)) {
                            return false; 
                        }
                        first = false;
                        }
                    //if the first piece encountered vertically is either a rook or a queen the king is under check
                    if(table[checkx][checky].getPiece().toString().equals(movesModel.BISHOP + " " + oppositecolor) || table[checkx][checky].getPiece().toString().equals(movesModel.QUEEN + " " + oppositecolor)) {
                            return false; 
                    }
                    break;
            }
            ++checkx;
            --checky;
        }
        
        collided=false;
        first = true;
        checkx = kingx-1;
        checky = kingy-1;
        
        //check straight down-left x
        while(!collided && checkx >= 0 && checky >= 0 ){
            if(table[checkx][checky].hasPiece()){
                    collided = true;
                    if(first){
                        if(table[checkx][checky].getPiece().toString().equals(movesModel.KING + " " + oppositecolor)) {
                            return false; 
                        }
                        first = false;
                        }
                    //if the first piece encountered vertically is either a rook or a queen the king is under check
                    if(table[checkx][checky].getPiece().toString().equals(movesModel.BISHOP + " " + oppositecolor) || table[checkx][checky].getPiece().toString().equals(movesModel.QUEEN + " " + oppositecolor)) {
                            return false; 
                    }
                    break;
            }
            --checkx;
            --checky;
        }
        
        //check enemy knight

        try {
	        if(table[kingx+2][kingy+1].hasPiece()){                    	
	        	if(table[kingx+2][kingy+1].getPiece().toString().equals(movesModel.KNIGHT + " " + oppositecolor)) {
	                return false;
	        	}
	        }
        }
        catch(Exception e){
        }

        try {
	        if(table[kingx+2][kingy-1].hasPiece()){                    	
	        	if(table[kingx+2][kingy+1].getPiece().toString().equals(movesModel.KNIGHT + " " + oppositecolor)) {
	                return false;
	        	}
	        }
        }
        catch(Exception e){
        }

        try {
	        if(table[kingx+1][kingy+2].hasPiece()){                    	
	        	if(table[kingx+2][kingy+1].getPiece().toString().equals(movesModel.KNIGHT + " " + oppositecolor)) {
	                return false;
	        	}
	        }
        }
        catch(Exception e){
        }
        
        try {
	        if(table[kingx-1][kingy+2].hasPiece()){                    	
	        	if(table[kingx+2][kingy+1].getPiece().toString().equals(movesModel.KNIGHT + " " + oppositecolor)) {
	                return false;
	        	}
	        }  
        }
        catch(Exception e){
        }

        try {
	        if(table[kingx-2][kingy+1].hasPiece()){                    	
	        	if(table[kingx+2][kingy+1].getPiece().toString().equals(movesModel.KNIGHT + " " + oppositecolor)) {
	                return false;
	        	}
	        } 
        }
        catch(Exception e){
        }

        try {
	        if(table[kingx-2][kingy-1].hasPiece()){                    	
	        	if(table[kingx+2][kingy+1].getPiece().toString().equals(movesModel.KNIGHT + " " + oppositecolor)) {
	                return false;
	        	}
	        } 
        }
        catch(Exception e){
        }
               
        try {
	        if(table[kingx+1][kingy-2].hasPiece()){                    	
	        	if(table[kingx+2][kingy+1].getPiece().toString().equals(movesModel.KNIGHT + " " + oppositecolor)) {
	                return false;
	        	}
	        }
        }
        catch(Exception e){
        }
            
        try {
	        if(table[kingx-1][kingy+-2].hasPiece()){                    	
	        	if(table[kingx+2][kingy+1].getPiece().toString().equals(movesModel.KNIGHT + " " + oppositecolor)) {
	                return false;
	        	}
	        }  
        }
        catch(Exception e){
        }
      
        return true;
    }
}
