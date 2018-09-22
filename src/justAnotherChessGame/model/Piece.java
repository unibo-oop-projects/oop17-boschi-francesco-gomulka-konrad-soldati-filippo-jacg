package justAnotherChessGame.model;

import justAnotherChessGame.util.Point;

public abstract class Piece {
    protected boolean moved;
    protected boolean color;
    protected Point point;

    // validMoves

    public Piece(final boolean color, final int x, final int y) {
        this.color = color;
        //initializing variables to false
        moved = false;
        point = new Point(x, y);
    }

    //TODO: probably should be a whole different class
    public Piece(final boolean color) {
        point = null;
        moved = false;
        this.color = color;
    }

    public int getX(){ 
        return point.getX();
    }

    public void setX(final int x){ 
        point.setX(x);
    }

    public int getY(){ 
        return point.getY();
    }

    public void setY(final int y){ 
        point.setY(y);
    }

    public void setPoint(Point p) {
        point.setX(p.getX());
        point.setY(p.getY());
    }


    public Point getPoint() {
        return point;
    }

    public boolean getMoved() {
        return this.moved;
    }

    public void setMoved(final boolean firstmove) {
        this.moved = firstmove;
    }

    // Get piece color as string
    public String getColor() {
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

    protected static boolean onBoard(int x,int y){
        if(x<8 && x>=0 && y<8 && y>=0)
            return true;
        return false;
    } 

    //check if the piece can move to the target x and y
    public boolean canEatTo(int finalx,int finaly) {    	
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
            } else { 			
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