package justAnotherChessGame.model;

import javafx.scene.layout.GridPane;

public class ChessBoard extends GridPane {
    //chessboard
    public Box[][] table = new Box[8][8];
    //last clicked cell
    public Box clickedSpace = null;
    
    King white_king = new King(true,0,0); //test purpose
    King black_king = new King(true,1,1); //test purpose
    
    public ChessBoard(boolean color) {
        super();
        for (int x = 0; x < table[0].length; x++)
        {
            for (int y = 0; y < table[1].length; y++)
            {
                boolean light = ( (x + y) % 2 != 0 ); 
                table[x][y] = new Box(light, x, y);

                //if white, add Spaces so ensured bottom left is 0,0
                //if Black, add Spaces so ensured bottom left is 7,7
                if (color) { 
                   this.add(table[x][y], x, 7 - y); 
                } else { 
                   this.add(table[x][y], 7 - x, y); 
                }

                // Gets values into event handler
                final int xVal = x;
                final int yVal = y;
                //runs things that happen when a space is clicked
                //table[x][y].setOnAction( e -> onSpaceClick(xVal, yVal) );
            }
        }
        //put pieces in start positions
        this.defineStartPositions();
    }
    
  //define the starting piece positions
    public void defineStartPositions()
    {
        // white pieces
        this.table[0][0].drawPiece( new Rook  (true) );
        this.table[1][0].drawPiece( new Knight(true) );
        this.table[2][0].drawPiece( new Bishop(true) );
        this.table[3][0].drawPiece( new Queen (true) );
        this.table[4][0].drawPiece( new King  (true) );
        this.table[5][0].drawPiece( new Bishop(true) );
        this.table[6][0].drawPiece( new Knight(true) );
        this.table[7][0].drawPiece( new Rook  (true) );

        for (int i = 0; i < this.table[0].length; i++)
            this.table[i][1].drawPiece( new Pawn(true) );

        // black pieces
        this.table[0][7].drawPiece( new Rook  (false) );
        this.table[1][7].drawPiece( new Knight(false) );
        this.table[2][7].drawPiece( new Bishop(false) );
        this.table[3][7].drawPiece( new Queen (false) );
        this.table[4][7].drawPiece( new King  (false) );
        this.table[5][7].drawPiece( new Bishop(false) );
        this.table[6][7].drawPiece( new Knight(false) );
        this.table[7][7].drawPiece( new Rook  (false) );

        for (int i = 0; i < this.table[0].length; i++)
            this.table[i][6].drawPiece( new Pawn(false) );
    }
    
    public Box getActiveSpace()
    {
        return this.clickedSpace;
    }
    
    public void setActiveSpace(Box s)
    {
        // Remove style from old active space
        if (this.clickedSpace != null)
            this.clickedSpace.getStyleClass().removeAll("selectedSpace");

        this.clickedSpace = s;

        // Add style to new active space
        if (this.clickedSpace != null)
            this.clickedSpace.getStyleClass().add("selectedSpace");
    }
    
    public boolean ValidateMove(MoveInfo move)
    {
    	Box oldb;
    	Box newb;
        Piece piece;
        Moves[] movelist;

    	// Check for null move
        if (move == null) { return false; }
        
        // Check if oldSpace in range
        try { oldb = table[move.getOldX()][move.getOldY()]; }
        catch (NullPointerException e) { return false; }

        // Check if newSpace in range
        try { newb = table[move.getNewX()][move.getNewY()]; }
        catch (NullPointerException e) { return false; }

        // Check if oldSpace is empty
        if (!oldb.hasPiece()) { return false; }
        
        piece = oldb.getPiece();
        movelist = piece.getMoves();
        return false; // NOT FINISHED
        
        
    }
    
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
}
