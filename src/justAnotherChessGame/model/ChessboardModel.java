package justAnotherChessGame.model;


import java.util.ArrayList;
import java.util.List;
import justAnotherChessGame.util.Point;

public class ChessboardModel {
    private final static int BOARD_SIZE = 8;
    private Piece[][] board;
    private King wking;
    private King bking;
    private MoveInfo lastMove = null;

    //TODO: are other constructors appropriate?
    public ChessboardModel(boolean standardBoard){
        board = new Piece[BOARD_SIZE][BOARD_SIZE];
        if(standardBoard) {
            //TODO: either generalize everything or leave this as is
            //For each color
            for(int player = 0; player < 2; player++) {
                boolean color = player == 0 ? true : false;
                //Insert pawns
                for(int c = 0; c < BOARD_SIZE; c++) {
                    addPiece(new Pawn(color, c, color ? 1 : 6));
                }
                //Insert rooks
                addPiece(new Rook(color, 0, color ? 0 : 7));
                addPiece(new Rook(color, 7, color ? 0 : 7));
                //Insert knights
                addPiece(new Knight(color, 1, color ? 0 : 7));
                addPiece(new Knight(color, 6, color ? 0 : 7));
                //Insert bishop
                addPiece(new Bishop(color, 2, color ? 0 : 7));
                addPiece(new Bishop(color, 5, color ? 0 : 7));
                //Insert queen and king
                addPiece(new Queen(color, 3, color ? 0 : 7));
                if(color) {
                    addPiece(wking = new King(color, 4, color ? 0 : 7));
                } else{
                    addPiece(bking = new King(color, 4, color ? 0 : 7));
                }
            }
        }
    }

    public ChessboardModel(List<MoveInfo> lm) {
        this(true);
        lm.stream().forEach(m -> move(m));
    }

    public Piece[][] getBoard() {
        return board;
    }

    public King getKing(boolean color){
        if(color) {
            return wking;
        }
        return bking;
    }


    protected boolean addPiece(Piece p) {
        int x = p.getPoint().getX();
        int y = p.getPoint().getY();
        // If the board is not empty, the piece cannot be added accordingly.
        if(board[x][y] != null) {
            return false;
        }
        board[x][y] = p;
        //TODO: maintain position of some pieces, such as Kings and Knights
        return true;
    }

    public List<Piece> getPieceOnBoard(){
        List<Piece> result = new ArrayList<Piece>();
        for(int i = 0; i < BOARD_SIZE; i++) {
            for(int j = 0; j < BOARD_SIZE; j++) {
                if(board[i][j] != null) {
                    result.add(board[i][j]);
                }
            }
        }
        return result;
    }

    /*
     * If possible, applies a move on the chessboard
     */
    public boolean move(MoveInfo move){
        // If move is legal, perform it
        if(MovesChecker.isLegal(this, move)) {
            applyMove(move);
            return true;
        } else {
            //TODO: consider logging wrong moves somewhere
            return false;
        }
    }
    //Given a legal move, applies it to the chessboard
    private void applyMove(MoveInfo move) {
        //we update board positions
        Point from = move.getFrom();
        Point to = move.getTo();
        Piece p = board[from.getX()][from.getY()];
        //Mark piece as moved
        p.setMoved(true);
        //untrack both
        if(board[to.getX()][to.getY()] != null) {
            untrack(board[to.getX()][to.getY()]);
        }
        untrack(p);
        //Update point
        p.setPoint(to);
        //promotion
        if(move.getPromotion() != null) {
            try {
                p = move.getPromotion().getConstructor(boolean.class, int.class, int.class).newInstance(p.isWhite(), p.getX(), p.getY());
            } catch (Exception ex) {
                System.out.println("There is a issue with this promotion!");
            }
        }
        //enpassant eat
        if(lastMove != null && p instanceof Pawn && lastMove.getEnPassant() && to.equals(new Point(lastMove.getTo().getX(),p.isWhite() ? lastMove.getTo().getY()+1 : lastMove.getTo().getY()-1))) {
            board[lastMove.getTo().getX()][lastMove.getTo().getY()] = null;
        }
        //track p
        track(p);
        board[to.getX()][to.getY()] = p;
        //remove old position
        board[from.getX()][from.getY()] = null;	
        lastMove = new MoveInfo(new Point(from), new Point(to));
        if(MoveInfo.canEnpassant(from, to, p)) {
            lastMove.setEnPassant(true);
        }
    }

    public MoveInfo getLast() {
        return lastMove;
    }

    private void track(Piece p) {
        // If piece is not interesting
        if(toTrack(p) == false) {
            return;
        }
        //TODO: implement
    }
    private void untrack(Piece p) {
        // If piece is not interesting
        if(toTrack(p) == false) {
            return;
        }
        //TODO: positions[p.Type].remove(p.Point);
    }

    //Track non-null Kings only
    //TODO: track knights?
    private boolean toTrack(Piece p) {
        return p != null && p instanceof King;
    }

    public Piece getSquare(Point p) {
        return board[p.getX()][p.getY()];
    }
}
