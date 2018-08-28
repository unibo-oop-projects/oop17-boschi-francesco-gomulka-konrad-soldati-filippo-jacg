package justAnotherChessGame.view;

import java.util.Arrays;
import java.util.List;

import javafx.scene.control.ListView;

public class TakenListView {
    private final List<String> blackList = Arrays.asList("black_tKing", "black_tQueen", "black_tBishop", "black_tKnight", "black_tRook");
    private final List<String> whiteList = Arrays.asList("white_tKing", "white_tQueen", "white_tBishop", "white_tKnight", "white_tRook");
    private  ListView<String> lista;    
    private  ListView<String> lista2;
    private  ListView<String> lista3;
}
