package justAnotherChessGame.controller;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import justAnotherChessGame.model.Bishop;
import justAnotherChessGame.model.King;
import justAnotherChessGame.model.Knight;
import justAnotherChessGame.model.MoveInfo;
import justAnotherChessGame.model.Pawn;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.model.Queen;
import justAnotherChessGame.model.Rook;
import justAnotherChessGame.model.movesModel;
import justAnotherChessGame.util.FileManagement;
import justAnotherChessGame.view.BoxView;
import justAnotherChessGame.view.CheckMateView;
import justAnotherChessGame.view.ChessboardView;
import justAnotherChessGame.view.GameView;
import justAnotherChessGame.view.PiecePromotionView;

public final class BoardController {
   private static BoxView clickedSpace;
   private static List<BoxView> reachableSpaces = new ArrayList<BoxView>();
    
    public static void logClicked(final int index) {
        final AnchorPane pane = new AnchorPane();
        pane.setPrefSize(768, 768);
        final Scene scene = new Scene(pane);
        final Stage stage = new Stage();
        stage.setTitle("Review");    
        pane.getChildren().add(GameView.createLogView());
        try(InputStream is = Files.newInputStream(Paths.get("res/img/Icon.png"))){
            final Image img = new Image(is);
            stage.getIcons().add(img);
        } catch(IOException e) {
            System.out.println("Couldn't load image" + Paths.get("res/img/Icon.png"));
        }
        scene.getStylesheets().add("justAnotherChessGame/view/style.css");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();  
    }
    
    public static void defineStartPositions(ChessboardView chessboard) {
        // white pieces
        chessboard.addPiece( 0, 0, new Rook(true, 0, 0) );
        chessboard.addPiece( 1, 0, new Knight(true, 1, 0) );
        chessboard.addPiece( 2, 0, new Bishop(true, 2, 0) );
        chessboard.addPiece( 3, 0, new Queen(true, 3, 0) );
        chessboard.addPiece( 4, 0, new King(true, 4, 0) );
        chessboard.addPiece( 5, 0, new Bishop(true, 5, 0) );
        chessboard.addPiece( 6, 0, new Knight(true, 6, 0) );
        chessboard.addPiece( 7, 0, new Rook(true, 7, 0) );
        for (int i = 0; i < 8; i++) {
            chessboard.addPiece(i, 1, new Pawn(true, i, 1) );
        }
        // black pieces
        chessboard.addPiece( 0, 7, new Rook(false, 0, 7) );
        chessboard.addPiece( 1, 7, new Knight(false, 1, 7) );
        chessboard.addPiece( 2, 7, new Bishop(false, 2, 7) );
        chessboard.addPiece( 3, 7, new Queen(false, 3, 7) );
        chessboard.addPiece( 4, 7, new King(false, 4, 7) );
        chessboard.addPiece( 5, 7, new Bishop(false, 5, 7) );
        chessboard.addPiece( 6, 7, new Knight(false, 6, 7) );
        chessboard.addPiece( 7, 7, new Rook(false, 7, 7) );
        for (int i = 0; i < 8; i++) {
            chessboard.addPiece( i, 6, new Pawn(false, i, 6));
        }
    }
    
    public static void loadPositions(final List<Piece>list, ChessboardView chessboard){
        for(final Piece x : list) {
            chessboard.addPiece(x.getX(), x.getY(), x);
        }
    }
    
    public static void onSpaceClicked(int x, int y, BoxView[][] chessboard) {
        final BoxView newSpace = chessboard[x][y];
        // if piece is selected
        if (BoardController.getClickedSpace() != null &&
        BoardController.getClickedSpace().getPiece() != null) {
        	//if selected space has a piece
        	if(newSpace.hasPiece()) {
        		//if its an enemy piece
    	        if(!newSpace.getPiece().getColor().equals(BoardController.getClickedSpace().getPiece().getColor())){
    	            //MoveInfo p = new MoveInfo(BoardController.getClickedSpace().getX(), BoardController.getClickedSpace().getY(), x, y);
    	            
    	            /*
    	            if (this.processMove(p) && !offlineMode) {
    	                // send move to other player
    	                if (this.sendMove(p)) {
    	                    // lock board
    	                    this.setDisable(true);
    	                }
    	            }
    	            */
    	        	
    	        	if(reachableSpaces.contains(newSpace)){
    	        		movesModel.Move(chessboard, new MoveInfo(getClickedSpace().getX(), getClickedSpace().getY(),x,y));
        	        	BoardController.ClickedSpace(null);
        	        	for(BoxView res : reachableSpaces) {
                                    res.notReachableBox();
                                }
    	        	}
    	        	else {
    	        		BoardController.ClickedSpace(null);
        	        	for(BoxView res : reachableSpaces) {
                                    res.notReachableBox();
                                }
    	        	}
    	        }
    	        //if its an ally
    	        else {
    	        	BoardController.ClickedSpace(null);
    	        	for(BoxView res : reachableSpaces) {
                            res.notReachableBox();
                        }
    	        }     		
        	}
        	//selected space is empty
	        else {
	        	if(reachableSpaces.contains(newSpace)){
	        		movesModel.Move(chessboard, new MoveInfo(getClickedSpace().getX(), getClickedSpace().getY(),x,y));
    	        	BoardController.ClickedSpace(null);
    	        	for(BoxView res : reachableSpaces) {
                        res.notReachableBox();
                    }
	        	}
	        }
        }
        //no piece was selected
        else{
            //if there's a piece on the selected square when no active square, you can move it!
            if (chessboard[x][y].hasPiece()){
                for(BoxView res : reachableSpaces) {
                    res.notReachableBox();
                }
                reachableSpaces.clear();
                for(BoxView res : movesModel.possibleMoves(chessboard, newSpace)) {
                    chessboard[res.getX()][res.getY()].reachableBox();
                    reachableSpaces.add(chessboard[res.getX()][res.getY()]);
                }
                //make active square clicked square
                BoardController.ClickedSpace(chessboard[x][y]);
            }
        }
    }
    
    public static void callCheckMate(boolean color) {
        CheckMateView.showCheckMateView(color);
    }
    
    public static void promotePiece(BoxView box, Piece p) {
        box.drawPiece(p);
    }
    
    public static void askForPromotion(BoxView box) {
        PiecePromotionView.createPromotionView(box);
    }
    
    public static void saveGame() {
        FileManagement.saveOnFile();
    }
    
    private static void ClickedSpace(final BoxView s){
       
        // Remove style from old active space
        if (BoardController.getClickedSpace() != null) {
            System.out.println("deselenting");
            BoardController.getClickedSpace().deselectBox();
        }

        BoardController.setClickedSpace(s);

        // Add style to new active space
        if (BoardController.getClickedSpace() != null) {
            System.out.println("selecting");
            BoardController.getClickedSpace().selectBox();

        }
    }
    
    public static void addTakenpiece(Piece p) {
        GameView.addTakenpiece(p);
    }
    
    public static BoxView getClickedSpace() {
        return BoardController.clickedSpace;
    }
    
    private static void setClickedSpace(BoxView b) {
        BoardController.clickedSpace = b;
    }
}
