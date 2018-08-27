package justAnotherChessGame.model;

import java.util.ArrayList;

public class Pawn extends Piece
{
    public Pawn(final boolean color, final int x, final int y){
        super(color,x,y);
    }

    protected Moves[] getMoves(){
    	Moves[] pawnm = {};
    	
    	//pawn moves depend on the color
    	final ArrayList<Moves> temp = new ArrayList<Moves>();
    	
    	if(this.color){
    		temp.add(Moves.UP);
    		
    		//in order to capture other pieces
    		temp.add(Moves.UP_RIGHT);
    		temp.add(Moves.UP_LEFT);
    		
    		//first move
    		if(!moved) {
    			temp.add(Moves.UP2);
    		}
    	}
    	else{
    		temp.add(Moves.DOWN);
    		
    		//in order to capture other pieces
    		temp.add(Moves.DOWN_RIGHT);
    		temp.add(Moves.DOWN_LEFT);
    		
    		//first move
    		if(!moved) {
    			temp.add(Moves.DOWN2);
    		}
    	}
    	
    	pawnm = temp.toArray(pawnm);
    	return pawnm;
    }

    protected boolean usesSingleMove(){
        return true;
    }
    
    public String getName(){
        return "Pawn";
    }
}