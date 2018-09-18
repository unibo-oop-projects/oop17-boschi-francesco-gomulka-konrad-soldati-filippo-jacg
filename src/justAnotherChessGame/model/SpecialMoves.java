package justAnotherChessGame.model;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

import justAnotherChessGame.util.Point;

public class SpecialMoves {
	
	//TODO: fix the use of coordinates
	public static List<MoveInfo> checkCastling(ChessboardModel chessboard, King king){
		//TODO: uncomment and refactor...
		return null;
		/*
		if(king.getMoved() || !MovesChecker.kingCheck(king)) {
			return null;
		}		
		
		List<MoveInfo> result = new ArrayList<>();
		for(int i = 1;i <= 3;i++){
			if(i>=3){
				if(chessboard.getSquare(new Point(king.getX()+3, king.getY())) != null && chessboard.getSquare(new Point(king.getX()+3, king.getY())).toString().equals("Rook "+ king.getColor()) && !chessboard.getSquare(new Point(king.getX()+3, king.getY())).getMoved()) {
					result.add(new MoveInfo(king.getX(),king.getY(),king.getX()+2,king.getY()));
					result.add(new MoveInfo(king.getX()+3,king.getY(),king.getX()+1,king.getY()));
				}				
			}	
			//if the space isn't empty break
			else if(chessboard.getSquare(new Point(king.getX()+i, king.getY())) != null) {
				break;
			}
			//either if the king goes under check trough that space
			//TODO: should use something like MovesChecker.isChecked(board, color)
			else if(!MovesChecker.isLegal(chessboard, new MoveInfo(king.getX(),king.getY(),king.getX()+i,king.getY()))){
				break;
			}
		}
		for(int i = -1;i >= -4;i--){
			if(i<=-4){
				if(chessboard.getSquare(new Point(king.getX()-4, king.getY())) != null && chessboard.getSquare(new Point(king.getX()-4, king.getY())).toString().equals("Rook "+ king.getColor()) && !chessboard.getSquare(new Point(king.getX()-4, king.getY())).getMoved()) {
					result.add(new MoveInfo(king.getX(),king.getY(),king.getX()-2,king.getY()));
					result.add(new MoveInfo(king.getX()-4,king.getY(),king.getX()-1,king.getY()));
				}
			}
			else if(chessboard.getSquare(new Point(king.getX()+i, king.getY())) != null) {
				break;
			}
			//TODO: should use something like MovesChecker.isChecked(board, color)
			else if(!MovesChecker.isLegal(chessboard, new MoveInfo(king.getX(),king.getY(),king.getX()+i,king.getY()))){
				break;
			}
		}
		
		if(result.size() > 0) {
			return result;
		}
		return null;
		*/
	}
	
	//TODO: are promotions ok?
	
	public static void piecePromote(Point p,Boolean color,Class<? extends Piece> newc){
		/*Object newp = null;
		try {
			Constructor<? extends Piece> constr = newc.getConstructor(Boolean.TYPE, Integer.TYPE,Integer.TYPE);
			newp = constr.newInstance(color,p.x,p.y);
		} catch(Exception e) {
	       	 System.out.println(e.getMessage());
        }
		chessboard.getBoard()[p.x][p.y] = (Piece)newp;*/
	}
}
