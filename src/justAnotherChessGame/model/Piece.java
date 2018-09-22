package justAnotherChessGame.model;

import justAnotherChessGame.util.Point;

public abstract class Piece {
    protected boolean moved;
    protected boolean color;
    protected Point point;

    // validMoves

    public Piece(final boolean color, final int x, final int y) {
        this.color = color;
        moved = false;
        point = new Point(x, y);
    }

    public int getX(){ 
        return point.getX();
    }
    public int getY(){ 
        return point.getY();
    }
	
    public void setPoint(Point p) {
    	point = new Point(p);
    }
    
    public Point getPoint() {
    	return new Point(point.getX(), point.getY());
    }

    public boolean getMoved() {
        return moved;
    }

    public void setMoved(final boolean firstMove) {
        moved = firstMove;
    }

    //TODO: Color's always been a boolean, so maybe refer to this with a different method name
    // Get piece color as string
    public String getColor() {
        if (color) {
            return "white";
        }
        else {
            return "black";
        }
    }

    // returns true if color is white
    public boolean isWhite() {
        return color;
    }

    public String toString(){
        return (getName() + " " + getColor());
    }
   
    protected boolean onBoard(){
    	return point.onBoard();
    }
    
    // Check if the piece can move to the target x and y
    public boolean canEatTo(Point to) {
    	// Copies current point
    	for(final Moves m : this.getMoves()){
    		Point current = new Point(point);
    		System.out.println("considering move " + m);
    		if(usesSingleMove()) {
    			current = Point.sum(current, new Point(m.getX(), m.getY()));
    			if(current.onBoard()) {    			
	    			if(current.equals(to)) {
	    		    	System.out.println(this + " in " + point + " can eat " + to);
	    				return true;
	    			}
    			}
    		} else { 			
	    		while(current.onBoard()){
	    			current = Point.sum(current, new Point(m.getX(), m.getY()));
	    			System.out.println("move " + this + " in " + current);
	    			if(current.onBoard()) {  
		    			if(current.equals(to)) {
		    		    	System.out.println(this + " in " + point + " can eat " + to);
		    				return true;
		    			}
	    			}
	    		}	    		
    		}
    	}
    	System.out.println(this + " in " + point + " cannot eat " + to);
		return false;
    }
    
    @Override
    public int hashCode() {
        int result = 0;
        switch(this.getName()) {
        case "King":{
            //System.out.println("case1");
            result += 1;
            break;
        }
        case "Queen":{
            //System.out.println("case2");
            result += 2;
            break;
        }
        case "Bishop":{
            //System.out.println("case3");
            result += 3;
            break;
        }
        case "Knight":{
            //System.out.println("case4");
            result += 4;
            break;
        }
        case "Rook":{
            //System.out.println("case5");
            result += 5;
            break;
        }
        case "Pawn":{
            //System.out.println("case6");
            result += 6;
            break;
        }
        }
        if(this.isWhite()) {
            result += 20;
        } else {
            result += 30;
        }
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == null) {
            return false;
        } else {
            return this.hashCode() == obj.hashCode();
        }
    }

    protected abstract Moves[] getMoves();
    protected abstract boolean usesSingleMove();
    public abstract String getName();

}