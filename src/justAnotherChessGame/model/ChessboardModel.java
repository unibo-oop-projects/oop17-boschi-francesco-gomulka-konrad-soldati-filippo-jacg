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
        //Mark piece as moved
        simulateMove(move);
        // LastMove need to be created as new to avoid exposing references
        lastMove = new MoveInfo(new Point(from), new Point(to));
        return;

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

    public Piece simulateMove(MoveInfo move) {
        Piece eaten = getSquare(move.getTo());
        Piece moving = getSquare(move.getFrom());
        Point to = move.getTo();
        Point from = move.getFrom();

        // Mark piece as moved
        moving.increaseMoved();


        // Promote piece if required
        if(move.getPromotion() != null) {
            try {
                moving = move.getPromotion().getConstructor(boolean.class, int.class, int.class).newInstance(moving.isWhite(), moving.getX(), moving.getY());
            } catch (Exception ex) {
                System.out.println("There is a issue with this promotion!");
            }
        }

        // Piece in From moves in To        
        moving.setPoint(to);
        board[to.getX()][to.getY()] = moving;
        
        // Piece in From gets removed
        board[from.getX()][from.getY()] = null;

        // Check EnPassant
        if(moving instanceof Pawn && eaten == null && from.getX() != to.getX()) {
            // Assigns the eaten piece
            eaten = board[to.getX()][from.getY()];
            // Clears the eaten piece
            board[to.getX()][from.getY()] = null;
        }

        // Check Castling
        if(moving instanceof King && Math.abs(from.getX() - to.getX()) == 2) {
            Point rookFrom = new Point(to.getX() == 6 ? 7 : 0, from.getY());
            Piece rook = getSquare(rookFrom);
            Point rookTo = new Point(rookFrom.getX() == 7 ? 5 : 3, rookFrom.getY());
            board[rookTo.getX()][rookTo.getY()] = rook;
            board[rookFrom.getX()][rookFrom.getY()] = null;
        }

        // Returns the eaten piece, that can be tracked
        return eaten;
    }

    public void undoMove(MoveInfo move, Piece eaten) {
        Piece moving = getSquare(move.getTo());
        Point from = move.getFrom();
        Point to = move.getTo();
        // Check promotion
        if(move.getPromotion() != null) {
            moving = new Pawn(moving.isWhite(), to.getX(), to.getY());
            // We make sure it will still be marked as moved
            moving.increaseMoved();
            moving.increaseMoved();
        }
        // Un-marks piece as moved
        moving.decreaseMoved();
        //Moves back moving
        moving.setPoint(from);
        board[from.getX()][from.getY()] = moving;
        // We place eaten where it was before, so it works in En Passant too
        Point prev = eaten == null ? to : eaten.getPoint();
        board[prev.getX()][prev.getY()] = eaten;
        // Check castling
        if(moving instanceof King && Math.abs(from.getX() - to.getX()) == 2) {
            // Restore rook
            Point rookFrom = new Point(to.getX() == 6 ? 7 : 0, from.getY());
            Point rookTo = new Point(rookFrom.getX() == 7 ? 5 : 3, rookFrom.getY());
            Piece rook = getSquare(rookTo);
            board[rookFrom.getX()][rookFrom.getY()] = rook;
            board[rookTo.getX()][rookTo.getY()] = null;
        }
    }
}
