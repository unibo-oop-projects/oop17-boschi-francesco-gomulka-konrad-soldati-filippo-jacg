package justAnotherChessGame.util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.jdom2.*;
import org.jdom2.input.SAXBuilder;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;
import javafx.application.Platform;
import justAnotherChessGame.model.Bishop;
import justAnotherChessGame.model.King;
import justAnotherChessGame.model.Knight;
import justAnotherChessGame.model.MoveInfo;
import justAnotherChessGame.model.Pawn;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.model.Queen;
import justAnotherChessGame.model.Rook;
import justAnotherChessGame.util.Point;

public class FileManagement {

	//TODO: GET NAME FROM PROMOTED
    public static void saveOnFile(File file, List<MoveInfo> moves){
    	//TODO: uncomment and fix
    	final Element root = new Element("Moves");
        final Document doc = new Document();
        for(final MoveInfo x : moves) {
        	Point from = x.getFrom();
        	Point to = x.getTo();
            final Element parent = new Element("Move");
            final Element child = new Element("StartX");
            child.addContent(Integer.toString(from.getX()));
            final Element child1 = new Element("StartY");
            child1.addContent(Integer.toString(from.getY()));
            final Element child2 = new Element("FinalX");
            child2.addContent(Integer.toString(to.getX()));
            final Element child3 = new Element("FinalY");
            child3.addContent(Integer.toString(to.getY()));
            final Element child4 = new Element("Promotion");
            child4.addContent(x.getPromotion() == null? "": x.getPromotion().getSimpleName());
            parent.addContent(child);
            parent.addContent(child1);
            parent.addContent(child2);
            parent.addContent(child3);
            parent.addContent(child4);
            root.addContent(parent);
        }
        doc.setRootElement(root);
        final XMLOutputter out = new XMLOutputter();
        out.setFormat(Format.getPrettyFormat());
        try {
            out.output(doc, new FileWriter(file));
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    
    
    public static List<MoveInfo> loadFromFile(File xmlFile) {
	final SAXBuilder builder = new SAXBuilder();
	List<MoveInfo> result = new ArrayList<MoveInfo>();
        try {
            final Document document = (Document) builder.build(xmlFile);
            final Element rootNode = document.getRootElement();
            final List<Element> list = rootNode.getChildren("Move");
            int oldX, oldY, newX, newY;
            String promotion = null;
            for (int i = 0; i < list.size(); i++) {
               final Element node = (Element) list.get(i);
               oldX = Integer.parseInt(node.getChildText("StartX"));
               oldY = Integer.parseInt(node.getChildText("StartY"));
               newX = Integer.parseInt(node.getChildText("FinalX"));
               newY = Integer.parseInt(node.getChildText("FinalY"));
               promotion = node.getChildText("Promotion");
               MoveInfo move = null;
               if(promotion.isEmpty() || promotion == null) {
                   move = new MoveInfo(new Point(oldX, oldY), new Point(newX, newY));
               } else {
                   move = new MoveInfo(new Point(oldX, oldY), new Point(newX, newY), generateClass(promotion));
               }
               result.add(move);
            }
        } catch (Exception io) {
            System.out.println("Exception" + io.getMessage());
        }
        return result;
    }
    
    public static Piece generatePiece(final String name, final boolean color, final int x, final int y) {
        Piece result = null;
        switch(name) {
            case "King":{
                result = new King(color, x, y);
                break;  
            } 
            case "Queen":{
                result = new Queen(color, x, y);
                break;  
            } 
            case "Bishop":{
                result = new Bishop(color, x, y);
                break;  
            } 
            case "Knight":{
                result = new Knight(color, x, y);
                break;  
            } 
            case "Rook":{
                result = new Rook(color, x, y);
                break;  
            } 
            case "Pawn":{
                result = new Pawn(color, x, y);
                break;  
            }
            default:{
                Platform.exit();
            }
        }
        return result;    
    }
    
    public static Class<? extends Piece> generateClass(final String name) {
        Class<? extends Piece> result = null;
        switch(name) {
            case "King":{
                result = King.class;
                break;  
            } 
            case "Queen":{
                result = Queen.class;
                break;  
            } 
            case "Bishop":{
                result = Bishop.class;
                break;  
            } 
            case "Knight":{
                result = Knight.class;
                break;  
            } 
            case "Rook":{
                result = Rook.class;
                break;  
            } 
            case "Pawn":{
                result = Pawn.class;
                break;  
            }
            default:{
                Platform.exit();
            }
        }
        return result;    
    }
}
