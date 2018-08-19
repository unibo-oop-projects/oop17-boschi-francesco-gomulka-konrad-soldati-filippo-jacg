package justAnotherChessGame.model;

import javafx.scene.layout.GridPane;

public class ChessBoard extends GridPane {
    //chessboard
    public Box[][] table = new Box[8][8];
    //last clicked cell
    public Box clickedSpace = null;
    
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
        /*
        this.table[0][0].drawPiece( new Rook  (true) );
        this.table[1][0].drawPiece( new Knight(true) );
        this.table[2][0].drawPiece( new Bishop(true) );
        this.table[3][0].drawPiece( new Queen (true) );
        this.table[4][0].drawPiece( new King  (true) );
        this.table[5][0].drawPiece( new Bishop(true) );
        this.table[6][0].drawPiece( new Knight(true) );
        this.table[7][0].drawPiece( new Rook  (true) );

        for (int i = 0; i < this.table[0].length; i++)
            this.table[i][1].setPiece( new Pawn(true) );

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
            this.table[i][6].setPiece( new Pawn(false) );
            */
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
}
