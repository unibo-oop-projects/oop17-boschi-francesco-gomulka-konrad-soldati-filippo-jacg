package justAnotherChessGame.model;

import java.util.List;

import javafx.scene.layout.GridPane;
import justAnotherChessGame.util.FileManagement;
import justAnotherChessGame.view.PiecePromotionView;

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
                //just to try methods
                //table[x][y].setOnMouseClicked(e->FileManagement.saveOnFile());
                //runs things that happen when a space is clicked
                //table[x][y].setOnAction( e -> onSpaceClick(xVal, yVal) );
            }
        }
    }
    
  //define the starting piece positions
    public void defineStartPositions()
    {
        // white pieces
        this.table[0][0].drawPiece( new Rook  (true, 0, 0) );
        this.table[1][0].drawPiece( new Knight(true, 1, 0) );
        this.table[2][0].drawPiece( new Bishop(true, 2, 0) );
        this.table[3][0].drawPiece( new Queen (true, 3, 0) );
        this.table[4][0].drawPiece( new King  (true, 4, 0) );
        this.table[5][0].drawPiece( new Bishop(true, 5, 0) );
        this.table[6][0].drawPiece( new Knight(true, 6, 0) );
        this.table[7][0].drawPiece( new Rook  (true, 7, 0) );

        for (int i = 0; i < this.table[0].length; i++)
            this.table[i][1].drawPiece( new Pawn(true, i, 1) );

        // black pieces
        this.table[0][7].drawPiece( new Rook  (false, 0, 7) );
        this.table[1][7].drawPiece( new Knight(false, 1, 7) );
        this.table[2][7].drawPiece( new Bishop(false, 2, 7) );
        this.table[3][7].drawPiece( new Queen (false, 3, 7) );
        this.table[4][7].drawPiece( new King  (false, 4, 7) );
        this.table[5][7].drawPiece( new Bishop(false, 5, 7) );
        this.table[6][7].drawPiece( new Knight(false, 6, 7) );
        this.table[7][7].drawPiece( new Rook  (false, 7, 7) );

        for (int i = 0; i < this.table[0].length; i++)
            this.table[i][6].drawPiece( new Pawn(false, i, 6) );
    }
    
    //define the starting piece positions
    public void loadPositions(List<Piece>list)
    {
        for(Piece x : list) {
            this.table[x.getX()][x.getY()].drawPiece(x);
        }
    }
    
    public Box getActiveSpace()
    {
        return this.clickedSpace;
    }
    
    public void setClickedSpace(Box s)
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
        try { 
            oldb = table[move.getOldX()][move.getOldY()]; 
        } catch (NullPointerException e) { 
            return false; 
        }

        // Check if newSpace in range
        try {
            newb = table[move.getNewX()][move.getNewY()]; 
        } catch (NullPointerException e) { 
            return false; 
        }

        // Check if oldSpace is empty
        if (!oldb.hasPiece()) { 
            return false; 
        }
        
        piece = oldb.getPiece();
        movelist = piece.getMoves();
        return false; // NOT FINISHED       
    }
    
    public Box[][] getTable(){
        return this.table;
    }
    
    public void onSpaceClick(int x, int y)
    {
        Box newSpace = table[x][y];
        // if piece is selected && user didn't click on allied piece
        if (this.clickedSpace != null &&
        this.clickedSpace.getPiece() != null &&
        newSpace.getPiece().getColor() != this.clickedSpace.getPiece().getColor())
        {
            MoveInfo p;
            p = new MoveInfo(this.clickedSpace.getX(), this.clickedSpace.getY(), x, y);

            /*
            if (this.processMove(p) && !offlineMode) {
                // send move to other player
                if (this.sendMove(p)) {
                    // lock board
                    this.setDisable(true);
                }
            }
            */

            //decouples space from space on board
            this.setClickedSpace(null);
        }
        else
        {
            //if there's a piece on the selected square when no active square
            if (table[x][y].getPiece() != null)
            {
                //make active square clicked square
                this.setClickedSpace(table[x][y]);
            }
        }
    }

    
   
}
