package justAnotherChessGame.view;


import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import justAnotherChessGame.controller.BoardController;
import justAnotherChessGame.controller.ScreenController;
import justAnotherChessGame.model.Game;
import justAnotherChessGame.util.AudioPlayer;

public class GameView {
    
    private static TakenListView lists = new TakenListView();
    
    public static void creategameView(final ChessboardView chessboard) {
        AudioPlayer.createPlayer("GameAudio");
        AudioPlayer.setVolume(0.1);
        AudioPlayer.startPlayer();      
        final BorderPane chess = new BorderPane();     
        //center of the view: the chessboard
        final StackPane center = new StackPane(chessboard);
        center.setPrefSize(768, 768);
        chess.setCenter(center);
        chess.setMaxHeight(768);
        chess.setMaxWidth(1024);
        //split pane to create 2 containers on the left
        final SplitPane sp = new SplitPane();
        sp.setPrefSize(256, 768);       
        //listviews creation. They will be the left panel               
        final StackPane s1 = new StackPane(lists.getLista2());
        final StackPane s2 = new StackPane(lists.getLista());
        final StackPane s3 = new StackPane(lists.getLista3());
        //set the height and width of the left containers
        s1.maxHeightProperty().bind(sp.widthProperty().multiply(0.53));
        s1.minHeightProperty().bind(sp.widthProperty().multiply(0.53));
        s3.minHeightProperty().bind(sp.widthProperty().multiply(0.53));
        s3.maxHeightProperty().bind(sp.widthProperty().multiply(0.53));
        chess.setLeft(sp);
        sp.getItems().addAll(s1, s2, s3);
        sp.setDividerPositions(0.3f, 0.6f, 0.9f);
        sp.setOrientation(Orientation.VERTICAL);
        //adding the scene to the controller and switching to it
        ScreenController.getIstance(new Scene(new BorderPane())).addScreen("ChessBoard", chess );
        ScreenController.getIstance(new Scene(new BorderPane())).activate("ChessBoard");
    }
    
    public static TakenListView getLists() {
        return lists;
    }
    
    public static BorderPane createLogView() {
        final BorderPane chess = new BorderPane();
        //center of the view: the chessboard
        final ChessboardView chessboard = new ChessboardView(true);
        final StackPane center = new StackPane(chessboard);
        BoardController.loadPositions(Game.getIstance().saveChessboardState(), chessboard);
        chess.setCenter(center);
        chess.setMaxHeight(768);
        chess.setMaxWidth(768);
        return chess;
    }
    
}
