package JACG.board;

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
                table[x][y].setOnAction( e -> onSpaceClick(xVal, yVal) );
            }
        }

        //put pieces in start positions
        this.defineStartPositions();
    }
    
}
