package justAnotherChessGame.model;

public enum Moves {

    UP(0,1),
    DOWN(0,-1),
    LEFT(-1,0),
    RIGHT(1,0),
    UP_LEFT(-1,1),
    UP_RIGHT(1,1),
    DOWN_LEFT(-1,-1),
    DOWN_RIGHT(1,-1),

    UP2(0,2),
    DOWN2(0,-2),

    KNIGHT_UPL(-1,2),
    KNIGHT_UPR(1,2),
    KNIGHT_LEFTU(-2,1),
    KNIGHT_LEFTD(-2,-1),
    KNIGHT_RIGHTU(2,1),
    KNIGHT_RIGHTD(2,-1),
    KNIGHT_DOWNL(-1,-2),
    KNIGHT_DOWNR(1,-2);

    private int x;
    private int y;

    public int getX(){ 
        return x; 
    }

    //TODO :CHECK IF ARE USED
    protected void setX(final int x){ 
        this.x = x; 
    }

    public int getY(){ 
        return y; 
    }

    protected void setY(final int y){ 
        this.y = y; 
    }

    private Moves(final int x, final int y){
        this.x = x;
        this.y = y;
    }

}
