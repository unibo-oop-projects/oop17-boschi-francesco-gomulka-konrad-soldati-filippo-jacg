package justAnotherChessGame.model;

import java.io.File;
import java.util.List;
import justAnotherChessGame.util.Point;

public abstract class Player {
    protected boolean color;
    protected GameModel game;
    public boolean getColor() {
        return this.color;
    }
    protected Player(boolean color) {
        this.color = color;
    }
    public abstract void notifyMove(MoveInfo m);
    public abstract void requestMove(MoveInfo m);
    public abstract List<MoveInfo> possibleMoves(Point p);
    public abstract void saveGame(File file);
    public void setGame(GameModel gameModel) {
        game = gameModel;
    }
}