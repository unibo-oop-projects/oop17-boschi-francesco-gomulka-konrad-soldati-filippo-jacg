package justAnotherChessGame.util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import justAnotherChessGame.model.Game;
import justAnotherChessGame.model.Piece;

public class FileManagement {
    
    public static void saveOnFile(){
        
        try (BufferedWriter br =  new BufferedWriter(new FileWriter("Save.txt")); ){
            List<Piece> lista = Game.getIstance().saveChessboardState();
            for(Piece x : lista) {
                br.write(x.getColor() + "_" + x.getName() + "["+ x.getX() +"]"+ "[" + x.getY() + "]");
                br.newLine();
            }
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    
    public static void loadFromFile() {
        
    }
}
