package justAnotherChessGame.util;

public class Point {
    public int x;
    public int y;

    public Point(final int x,final int y){
        this.x=x;
        this.y=y;
    }

    //Creates a copy of a given point
    public Point(Point point) {
        x = point.getX();
        y = point.getY();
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

    public boolean onBoard(){
        if(x<8 && x>=0 && y<8 && y>=0) {
            return true;
        }
        return false;
    }
    //Basic math operators
    public static Point sum(Point a, Point b) {
        return new Point(a.getX() + b.getX(), a.getY() + b.getY());
    }
    public static Point subtract(Point a, Point b) {
        return new Point(a.getX() - b.getX(), a.getY() - b.getY());
    }
    public static Point mul(Point a, int k) {
        return new Point(a.getX() * k, a.getY() * k);
    }

    @Override
    public boolean equals(Object obj) {
    	if(obj instanceof Point) {
    		if(this.x == ((Point)obj).x && this.y == ((Point)obj).y) {
    			return true;
    		}
    	}
        return false;
    }
    
    @Override
    public int hashCode() {
        return 0;
        
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
