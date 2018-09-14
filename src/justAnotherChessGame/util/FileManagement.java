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
import justAnotherChessGame.model.ChessboardModel;
import justAnotherChessGame.model.Game;
import justAnotherChessGame.model.King;
import justAnotherChessGame.model.Knight;
import justAnotherChessGame.model.MoveInfo;
import justAnotherChessGame.model.MovesHistory;
import justAnotherChessGame.model.Pawn;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.model.Queen;
import justAnotherChessGame.model.Rook;
import justAnotherChessGame.view.ChessboardView;
public class FileManagement {

    public static void saveOnFile(File file, MovesHistory moves){
        final Element root = new Element("Moves");
        final Document doc = new Document();
        for(final MoveInfo x : moves.getMoves()) {
            final Element parent = new Element("Move");
            final Element child = new Element("StartX");
            child.addContent(Integer.toString(x.getOldX()));
            final Element child1 = new Element("StartY");
            child1.addContent(Integer.toString(x.getOldY()));
            final Element child2 = new Element("FinalX");
            child2.addContent(Integer.toString(x.getNewX()));
            final Element child3 = new Element("FinalY");
            child3.addContent(Integer.toString(x.getNewY()));
            parent.addContent(child);
            parent.addContent(child1);
            parent.addContent(child2);
            parent.addContent(child3);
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
    
    
    public static void loadFromFile(File xmlFile) {
        final SAXBuilder builder = new SAXBuilder();
        ChessboardModel chess = new ChessboardModel();
        ChessboardView chess1 = new ChessboardView(true);
        Game.getIstance();
        try {
            final Document document = (Document) builder.build(xmlFile);
            final Element rootNode = document.getRootElement();
            final List<Element> list = rootNode.getChildren("Move");
            int oldX, oldY, newX, newY;
            for (int i = 0; i < list.size(); i++) {
               final Element node = (Element) list.get(i);
               System.out.println(node.getChildText("StartX") + "--" + node.getChildText("StartY"));
               oldX = Integer.parseInt(node.getChildText("StartX"));
               oldY = Integer.parseInt(node.getChildText("StartY"));
               newX = Integer.parseInt(node.getChildText("FinalX"));
               newY = Integer.parseInt(node.getChildText("FinalY"));
               MoveInfo move = new MoveInfo(oldX, oldY, newX, newY);
               Game.getIstance().getChessBoard().makeMove(move);
               Game.getIstance().getChesss().Move(move);
               Game.getIstance().getHistory().addMove(move);
            }
        } catch (Exception io) {
            System.out.println("Exception" + io.getMessage());
        }
        Game.getIstance().loadGame();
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
}
