package justAnotherChessGame.model;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

import justAnotherChessGame.util.Point;

public class SpecialMoves {
	
	public static List<MoveInfo> checkCastling(King king){
		
		if(king.getMoved() || !MovesChecker.kingCheck(king)) {
			return null;
		}		
		
		List<MoveInfo> result = new ArrayList<>();
		
		for(int i = 1;i <= 3;i++){
			if(i>=3){
				if(Game.getIstance().getChesss().getSquare(king.getX()+3, king.getY()) != null && Game.getIstance().getChesss().getSquare(king.getX()+3, king.getY()).toString().equals("Rook "+ king.getColor()) && !Game.getIstance().getChesss().getSquare(king.getX()+3, king.getY()).getMoved()) {
					result.add(new MoveInfo(king.getX(),king.getY(),king.getX()+2,king.getY()));
					result.add(new MoveInfo(king.getX()+3,king.getY(),king.getX()+1,king.getY()));
				}				
			}	
			//if the space isn't empty break
			else if(Game.getIstance().getChesss().getSquare(king.getX()+i, king.getY()) != null) {
				break;
			}
			//either if the king goes under check trough that space
			else if(!MovesChecker.SimulateMove(new MoveInfo(king.getX(),king.getY(),king.getX()+i,king.getY()))){
				break;
			}
		}
		
		for(int i = -1;i >= -4;i--){
			if(i<=-4){
				if(Game.getIstance().getChesss().getSquare(king.getX()-4, king.getY()) != null && Game.getIstance().getChesss().getSquare(king.getX()-4, king.getY()).toString().equals("Rook "+ king.getColor()) && !Game.getIstance().getChesss().getSquare(king.getX()-4, king.getY()).getMoved()) {
					result.add(new MoveInfo(king.getX(),king.getY(),king.getX()-2,king.getY()));
					result.add(new MoveInfo(king.getX()-4,king.getY(),king.getX()-1,king.getY()));
				}
			}
			else if(Game.getIstance().getChesss().getSquare(king.getX()+i, king.getY()) != null) {
				break;
			}
			else if(!MovesChecker.SimulateMove(new MoveInfo(king.getX(),king.getY(),king.getX()+i,king.getY()))){
				break;
			}
		}
		
		if(result.size() > 0) {
			return result;
		}
		return null;
	}
	
	public static void piecePromote(Point p,Boolean color,Class<? extends Piece> newc){
		Object newp = null;
		try {
			Constructor<? extends Piece> constr = newc.getConstructor(Boolean.TYPE, Integer.TYPE,Integer.TYPE);
			newp = constr.newInstance(color,p.x,p.y);
		} catch(Exception e) {
	       	 System.out.println(e.getMessage());
        }
		Game.getIstance().getChesss().getBoard()[p.x][p.y] = (Piece)newp;
	}
}
