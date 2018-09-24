package justAnotherChessGame.model;

import java.io.File;
import java.util.List;

import justAnotherChessGame.controller.Controller;
import justAnotherChessGame.controller.ControllerImpl;
import justAnotherChessGame.util.Point;

public class LocalPlayer extends Player {

    public LocalPlayer(boolean color) {
        super(color);
    }

    private boolean controlsBoard() {
        return controller != null;
    }
    private Controller controller;
    public void setController(Controller c) {
        System.out.println("set controller player");
        controller = c;
    }

    @Override
    public void notifyMove(MoveInfo m) {
        //TODO: make async
        if(controlsBoard()) {
            //TODO: remove dbg print
            System.out.println("notifying move to bc");
            controller.notifyMove(m);
        }
    }

    @Override
    public void requestMove(MoveInfo m) {
        //TODO: make async
        game.requestMove(m);
    }

    @Override
    public List<MoveInfo> possibleMoves(Point p) {
        return game.getValidMoves(p);
    }

    public List<MoveInfo> saveGame() {
        return this.game.saveGame();
    }

    public List<MoveInfo> getList(int index){
        return this.game.getHistoryTill(index);
    }

    public int getMoveCount(){
        return this.game.getMovesCount();
    }

}
