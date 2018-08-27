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
import justAnotherChessGame.model.Game;
import justAnotherChessGame.model.King;
import justAnotherChessGame.model.Knight;
import justAnotherChessGame.model.Pawn;
import justAnotherChessGame.model.Piece;
import justAnotherChessGame.model.Queen;
import justAnotherChessGame.model.Rook;
public class FileManagement {

    public static void saveOnFile(){
        final Element root = new Element("Pieces");
        final Document doc = new Document();
        final List<Piece> list = Game.getIstance().saveChessboardState();
        for(final Piece x : list) {
            final Element parent = new Element("Piece");
            final Element child = new Element("Color");
            child.addContent(x.getColor());
            final Element child1 = new Element("Name");
            child1.addContent(x.getName());
            final Element child2 = new Element("X");
            child2.addContent(Integer.toString(x.getX()));
            final Element child3 = new Element("Y");
            child3.addContent(Integer.toString(x.getY()));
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
            out.output(doc, new FileWriter(new File("Saving.xml")));
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    
    
    public static List<Piece> loadFromFile() {
        final SAXBuilder builder = new SAXBuilder();
        final File xmlFile = new File("Saving.xml");
        final List<Piece> lista = new ArrayList<Piece>();
        try {
            final Document document = (Document) builder.build(xmlFile);
            final Element rootNode = document.getRootElement();
            final List<Element> list = rootNode.getChildren("Piece");
            String name, color;
            int x, y;
            for (int i = 0; i < list.size(); i++) {
               final Element node = (Element) list.get(i);
               color = node.getChildText("Color");
               name = node.getChildText("Name");
               x = Integer.parseInt(node.getChildText("X"));
               y = Integer.parseInt(node.getChildText("Y"));
               lista.add(generatePiece(name, color.equals("white") ? true : false, x, y));
            }
        } catch (Exception io) {
            System.out.println(io.getMessage());
        } 
        return lista;
    }
    
    private static Piece generatePiece(final String name, final boolean color, final int x, final int y) {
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
