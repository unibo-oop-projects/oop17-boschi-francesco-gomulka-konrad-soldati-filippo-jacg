package justAnotherChessGame.model;

public class movesModel {
    /*
    public boolean KingCheck(boolean iswhite)
    {
        int kingx;
        int kingy;

        int checkx;
        int checky;
        String oppositecolor;
        
        boolean collided = false;
        
        //get the coordinates of the king to check
        if(iswhite)
        {
                kingx = white_king.getX();
            kingy = white_king.getY();
            oppositecolor = "black";
        }
        else
        {
                kingx = black_king.getX();
            kingy = black_king.getY();  
            oppositecolor = "white";
        }
        
        //position of checked coordinate
        checkx = kingx;
        checky = kingy+1;
        
        //check straight down x
        while(!collided && checky < 7)
        {
                if(table[checkx][checky].hasPiece())
                {
                        collided = true;
                        //if the first piece encountered vertically is either a rook or a queen the king is under check
                        if(table[checkx][checky].getPiece().getName().toString().equals("Rook " + oppositecolor) || table[checkx][checky].getPiece().getName().toString().equals("Queen " + oppositecolor))
                                return true; 
                        break;
                }
                ++checky;
        }
        
        collided=false;
        checkx = kingx;
        checky = kingy-1;
        
        //check straight up x
        while(!collided && checky >= 0)
        {
                if(table[checkx][checky].hasPiece())
                {
                        collided = true;
                        //if the first piece encountered vertically is either a rook or a queen the king is under check
                        if(table[checkx][checky].getPiece().getName().toString().equals("Rook " + oppositecolor) || table[checkx][checky].getPiece().getName().toString().equals("Queen " + oppositecolor))
                                return true; 
                        break;
                }
                --checky;
        }
        
        collided=false;
        checkx = kingx+1;
        checky = kingy;
        
        //check straight right x
        while(!collided && checkx < 8)
        {
                if(table[checkx][checky].hasPiece())
                {
                        collided = true;
                        //if the first piece encountered vertically is either a rook or a queen the king is under check
                        if(table[checkx][checky].getPiece().getName().toString().equals("Rook " + oppositecolor) || table[checkx][checky].getPiece().getName().toString().equals("Queen " + oppositecolor))
                                return true; 
                        break;
                }
                ++checkx;
        }
        
        collided=false;
        checkx = kingx-1;
        checky = kingy;
        
        //check straight left x
        while(!collided && checkx >= 0)
        {
                if(table[checkx][checky].hasPiece())
                {
                        collided = true;
                        //if the first piece encountered vertically is either a rook or a queen the king is under check
                        if(table[checkx][checky].getPiece().getName().toString().equals("Rook " + oppositecolor) || table[checkx][checky].getPiece().getName().toString().equals("Queen " + oppositecolor))
                                return true; 
                        break;
                }
                --checkx;
        }
        
        return false; //NOT FINISHED
    }
    */
}
