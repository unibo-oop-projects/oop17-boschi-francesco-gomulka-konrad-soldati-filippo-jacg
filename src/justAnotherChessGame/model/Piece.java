package justAnotherChessGame.model;

public abstract class Piece
{
    protected boolean moved;
    protected boolean color;
    protected int x;
    protected int y;

    // validMoves

    public Piece(final boolean color, final int x, final int y)
    {
        this.color = color;
        //initializing variables to false
        moved = false;
        this.x = x;
        this.y = y;
    }

    public int getX(){ 
        return x; 
    }
    
    public void setX(final int x){ 
        this.x = x; 
    }

    public int getY(){ 
        return y; 
    }
	
    public void setY(final int y){ 
        this.y = y; 
    }
    
    public boolean getMoved(){
        return this.moved;
    }

    public void setMoved(final boolean firstmove){
        this.moved = firstmove;
    }

    // Get piece color as string
    public String getColor(){
        if (this.color) {
            return "white";
        }
        else {
            return "black";
        }
    }

    // returns true if color is white
    public boolean isWhite() {
        return this.color;
    }

    public String toString(){
        return (this.getName() + " " + this.getColor());
    }
    
    protected static boolean onBoard(int x,int y)
    {
    	if(x<8 && x>=0 && y<8 && y>=0)
    		return true;
    	return false;
    } 
    
    //check if the piece can move to the target x and y
    public boolean canMoveTo(int finalx,int finaly)
    {    	
    	int x,y;
    	for(final Moves m : this.getMoves()){
    		x=this.getX();
    		y=this.getY();
    		
    		if(this.usesSingleMove()) {
    			x+=m.getX();
    			y+=m.getY();
    			if(onBoard(x,y)) {    			
	    			if(x == finalx && y == finaly) {
	    				return true;
	    			}
    			}
    		}
    		else { 			
	    		while(onBoard(x,y)){
	    			x+=m.getX();
	    			y+=m.getY();
	    			if(onBoard(x,y)) {  
		    			if(x == finalx && y == finaly) {
		    				return true;
		    			}
	    			}
	    		}	    		
    		}
    	}		
		return false;
    }
    

    protected abstract Moves[] getMoves();
    protected abstract boolean usesSingleMove();
    public abstract String getName();
}