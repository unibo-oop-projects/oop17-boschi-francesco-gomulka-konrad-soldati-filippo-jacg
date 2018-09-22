package justAnotherChessGame.controller;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import justAnotherChessGame.model.MoveInfo;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.model.MovesChecker;
import justAnotherChessGame.util.Point;
import justAnotherChessGame.view.BoxView;
import justAnotherChessGame.view.CheckMateView;
import justAnotherChessGame.view.ChessboardView;
import justAnotherChessGame.view.GameView;
import justAnotherChessGame.view.PiecePromotionView;
import justAnotherChessGame.model.Player;
import justAnotherChessGame.model.LocalPlayer;

/**
 * Class used as interface between LocalPlayer and View.
 */
public final class Controller {

    private LocalPlayer whitePlayer;
    private LocalPlayer blackPlayer;
    //TODO: make non static reference
    private ChessboardView chessboard;
    private boolean saved = false;
    private BoxView clickedSpace;
    private List<BoxView> reachableSpaces = new ArrayList<BoxView>();

    public Controller(LocalPlayer white, LocalPlayer black) {
        // Assigns board control to one of the players
        whitePlayer = white;
        blackPlayer = black;
        whitePlayer.setController(this);
        //Creates and sets the initial chessboard
        chessboard = new ChessboardView(true, this);
        chessboard.defineStartPositions();
        //Creates the proper gameView
        GameView.creategameView(chessboard, this);
    }


    /**
     * Function used to create the view of the chessboard when the user click on a log.
     * @param index: the index used to identify the log.
     */
    public void logClicked(int index) {
        ChessboardView cb = null;
        List<MoveInfo> list = null;
        if(whitePlayer != null) {
            //since the move log is shown on the opposite direction, we need to start counting from the last
            list = whitePlayer.getList(whitePlayer.getMoveCount() - index);
        } else if(blackPlayer != null) {
            list = blackPlayer.getList(blackPlayer.getMoveCount() - index);
        }
        cb = new ChessboardView(true, list);
        System.out.println(list.size());
        GameView.createLogView(cb);
    }

    /**
     * Function used to manage the click on a cell of the chessboard.
     * @param x: The first coordinate of the cell clicked.
     * @param y: The second coordinate of the cell clicked.
     */
    public void onSpaceClicked(int x, int y) {
        final BoxView[][] boxes = chessboard.getTable();
        final BoxView newSpace = boxes[x][y];
        // if there is already a selected piece
        //TODO: calls to getters within the same class?
        if (getClickedSpace() != null && getClickedSpace().getPiece() != null) {
            Piece p = clickedSpace.getPiece();
            //Click on "apparently legal" position
            if(reachableSpaces.contains(newSpace)) {
                Point to = new Point(x, y);
                Point from = new Point(clickedSpace.getX(), clickedSpace.getY());
                Class<? extends Piece> promotion = null;
                if(MovesChecker.willPromote(p, to)) {
                    promotion = askForPromotion(p);
                    //If nothing was chosen, we just ignore this request
                    if(promotion == null)
                        return;
                }
                MoveInfo move = new MoveInfo(from, to, promotion);
                Player owner = p.isWhite() ? whitePlayer : blackPlayer;
                owner.requestMove(move);
            }
            //Move's been requested / not valid
            deselect();
        }
        //no piece was selected
        else{
            //if there's a piece on the selected square when no active square, you can move it!
            if (boxes[x][y].hasPiece()){
                for(BoxView res : reachableSpaces) {
                    res.notReachableBox();
                }
                reachableSpaces.clear();
                Piece pi = boxes[x][y].getPiece();
                // ask the owner of the piece about the possible moves
                Player owner = (pi.isWhite()) ? whitePlayer : blackPlayer;
                for(MoveInfo res : owner.possibleMoves(new Point(newSpace.getX(), newSpace.getY()))){
                    Point p = res.getTo();
                    boxes[p.getX()][p.getY()].reachableBox();
                    reachableSpaces.add(boxes[p.getX()][p.getY()]);
                }
                //make active square clicked square
                ClickedSpace(boxes[x][y]);
            }
        }
    }

    /**
     * Function used to set all the reachable boxes as unreachable, updating the list and their Css.
     */
    public void deselect() {
        for(BoxView b : reachableSpaces) {
            b.notReachableBox();
        }
        ClickedSpace(null);
    }

    //TODO: define how to implement
    public void callCheckMate(boolean color) {
        CheckMateView.showCheckMateView(color);
    }


    /**
     * Function used when a Pawn reaches the end of the chessboard and must be promoted.
     * @param p: The pawn that will be promoted.
     * @return> The piece chosen by the user.
     */
    public Class<? extends Piece> askForPromotion(Piece p) {
        Class<? extends Piece> x = PiecePromotionView.showPromotionView(p.isWhite());
        System.out.println("class is " + x);
        return x;
    }

    /**
     * Function used to save the game.
     * @param file: The output file.
     */
    public void saveGame(File file) {
        if(whitePlayer != null) {
            whitePlayer.saveGame(file);
        } else if(blackPlayer != null) {
            blackPlayer.saveGame(file);
        }
    }

    /**
     * Function used after a chessboard box is clicked to keep track of the last space clicked and to add CSS.
     * @param s: The clicked cell.
     */
    private void ClickedSpace(final BoxView s){     
        // Remove style from old active space
        if (getClickedSpace() != null) {
            getClickedSpace().deselectBox();
        }
        setClickedSpace(s);
        // Add style to new active space
        if (getClickedSpace() != null) {
            getClickedSpace().selectBox();
        }
    }

    /**
     * Function used to update the view when a piece is taken.
     * @param p: The piece taken.
     */
    public void addTakenpiece(Piece p) {
        GameView.addTakenpiece(p);
    }

    /**
     * Function used to get the clicked space
     * @return: The last clicked space.
     */
    public BoxView getClickedSpace() {
        return clickedSpace;
    }

    /**
     * Function used to set the last clicked space.
     * @param b: The new space.
     */
    private void setClickedSpace(BoxView b) {
        clickedSpace = b;
    }

    /**
     * Function used to notify a move when is performed to the view.
     * @param m: The move performed.
     */
    public void notifyMove(MoveInfo m) {
        this.saved = false;
        Point from = m.getFrom();
        Point to = m.getTo();
        if(chessboard.getTable()[to.getX()][to.getY()].hasPiece()) {
            GameView.addTakenpiece(chessboard.getTable()[to.getX()][to.getY()].getPiece());
        }
        Piece p = chessboard.getTable()[from.getX()][from.getY()].getPiece();
        GameView.addLog(p, m);
        chessboard.drawMove(m);
    }

    /**
     * Function used to know if the game has been saved  afer the last move performed.
     * @return: A boolean indicating if is already saved.
     */
    public boolean getSaved() {
        return this.saved;
    }

    /**
     * Function used to set the game as saved.
     */
    public void setSaved() {
        this.saved = true;
    }
}
