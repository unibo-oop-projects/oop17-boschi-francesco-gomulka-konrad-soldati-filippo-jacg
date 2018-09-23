package justAnotherChessGame.view;

import justAnotherChessGame.model.Piece;

/**
 * Interface used to draw and manage every box of the chessboard.
 */
public interface BoxView {

    /**
     * Function used to know if a box contains or not a piece.
     * @return: True if the boxs contains a piece, false otherwise.
     */
    public boolean hasPiece();
    
    /**
     * Function used to get the piece contained in the box.
     * @return
     */
    public Piece getPiece();
    
    /**
     * Function used to apply the reachable CSS to the box and mark it as reachable.
     */
    public void reachableBox();
    
    /**
     * Function used to remove the reachable CSS to the box and mark it as not reachable.
     */
    public void notReachableBox();
    
    /**
     * Function used to apply the select CSS to the box and mark it as selected.
     */
    public void selectBox();
    
    /**
     * Function used to remove the CSS to the box and mark it as not selected.
     */
    public void deselectBox();
    
    /**
     * Function used to draw a piece in the box.
     * @param piece: The piece to draw.
     */
    public void drawPiece(final Piece piece);
    
    /**
     * Function used to resize the box when the view size changes.
     */
    public void resize();
    
    /**
     * Function used to get the first coordinate of the box.
     * @return: The first coordinate of the box.
     */
    public int getX();
    
    /**
     * Function used to get the second coordinate of the box.
     * @return: The second coordinate of the box.
     */
    public int getY();
}
