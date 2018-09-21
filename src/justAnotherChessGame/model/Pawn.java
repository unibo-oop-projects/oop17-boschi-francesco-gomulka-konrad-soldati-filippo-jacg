package justAnotherChessGame.model;

import java.util.ArrayList;

import justAnotherChessGame.util.Point;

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

            //in order to capture other pieces
            temp.add(Moves.UP_RIGHT);
            temp.add(Moves.UP_LEFT);
            /*
             * TODO: reasonable way to compute and stop "path-like" moves, 
             * such as Moves.UP2 or Moves.DOWN2
             * It's not behaving correctly because (for pawns) it currently stop looking
             * for any kind of moves after it finds an obstacle, but you can still move 
             * diagonally in that case. Changing the order of the moves properly fixed this,
             * but it's meant just a temporary workaround.
             */
            temp.add(Moves.UP);
            //first move
            if(!moved) {
                temp.add(Moves.UP2);
            }
        } else{
            //in order to capture other pieces
            temp.add(Moves.DOWN_RIGHT);
            temp.add(Moves.DOWN_LEFT);
            /*
             * Read the same comment regarding white-colored pawns
             */
            temp.add(Moves.DOWN);
            //first move
            if(!moved) {
                temp.add(Moves.DOWN2);
            }
        }

        pawnm = temp.toArray(pawnm);
        return pawnm;
    }
    
    @Override
    public boolean canEatTo(Point to){
    	System.out.println(point + ", " + to);
    	int deltaY = color ? 1 : -1;
    	System.out.println("delta richiesto: " + deltaY + ", +- 1");
    	Point delta = Point.subtract(to, point);
    	System.out.println("vero delta: " + delta);
    	//diff(Y) = deltaY, diff(X) = +-1
    	return delta.getY() == deltaY && (delta.getX() == 1 || delta.getX() == -1);
    }

    protected boolean usesSingleMove(){
        return true;
    }

    public String getName(){
        return "Pawn";
    }
}