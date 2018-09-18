package justAnotherChessGame.view;

import javafx.scene.layout.GridPane;
import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.model.MoveInfo;
import justAnotherChessGame.model.Piece;

public class ChessboardView extends GridPane {
	
	private BoxView[][] table = new BoxView[8][8];
	
	public ChessboardView(boolean color) {
        super();
        initialize(color);
    }
	
	private void initialize(boolean color) {
<<<<<<< HEAD
            for (int x = 0; x < table[0].length; x++){
                for (int y = 0; y < table[1].length; y++) {
                    final boolean light = ( (x + y) % 2 != 0 ); 
                    table[x][y] = new BoxView(light, x, y);
    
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
                    table[x][y].setOnAction( e -> BoardController.onSpaceClicked(xVal, yVal, this.table) );
                    //table[x][y].setOnAction(e->BoardController.callCheckMate(false));
                }
=======
		//TODO: user proper length
        for (int x = 0; x < table[0].length; x++){
            for (int y = 0; y < table[1].length; y++) {
                final boolean light = ((x + y) % 2 != 0 ); 
                table[x][y] = new BoxView(light, x, y);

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
                table[x][y].setOnAction( e -> BoardController.onSpaceClicked(xVal, yVal, this.table) );
                //table[x][y].setOnAction(e->BoardController.askForPromotion(table[xVal][yVal]));
>>>>>>> develop
            }
        }
	}

	
	public void disabelAllSpaces() {
	    for (int x = 0; x < table[0].length; x++){
                for (int y = 0; y < table[1].length; y++) {
                    table[x][y].setDisable(true);
                }
            }
	}
	
	public void addPiece(int x, int y, Piece p) {
		this.table[x][y].drawPiece(p);
	}
	
	public BoxView[][] getTable(){
	    return table;
	}
}
