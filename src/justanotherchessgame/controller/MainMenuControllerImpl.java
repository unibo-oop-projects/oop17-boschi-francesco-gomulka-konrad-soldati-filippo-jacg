package justanotherchessgame.controller;

import java.io.File;
import javafx.scene.layout.Pane;
import justanotherchessgame.model.MinMaxAIPlayer;
import justanotherchessgame.model.Player;
import justanotherchessgame.util.FileManagement;
import justanotherchessgame.view.main.MainMenuView;
import justanotherchessgame.view.main.MainMenuViewImpl;
import justanotherchessgame.model.LocalPlayer;
import justanotherchessgame.model.BlitzGame;
import justanotherchessgame.model.GameModel;
import justanotherchessgame.model.GameModelClassic;

/**
 * This class is interposed between user and main menu view, and it's able to manage all the interactions between user and view.
 */
public class MainMenuControllerImpl implements MainMenuController {

    private final MainMenuView view;
    private boolean mode;
    private File gameFile;
    private boolean localColor;
    private int IAtype;

    /**
     * Class constructor.
     */
    public MainMenuControllerImpl() {
        view = new MainMenuViewImpl(this);
    }

    @Override
    public final Pane createMainMenuView() {
        return view.createContent();
    }

    @Override
    public final void createNewGame() {
        final LocalPlayer white = new LocalPlayer(true);
        final LocalPlayer black = new LocalPlayer(false);
        new GameModelClassic(white, black);
        //setup view
        new ControllerImpl(white, black);
        //TODO: actually , the controller creates the gameView by himself.
        //not sure it's the right approach but other stuff was uglier otherwise...
    }

    @Override
    public final void resize() {
        view.resize();
    }

    @Override
    public final void createNewAIGame() {
        final LocalPlayer white = new LocalPlayer(true);
        final MinMaxAIPlayer black = new MinMaxAIPlayer(false);
        new GameModelClassic(white, black);
        new ControllerImpl(white, null);
    }

    @Override
    public final void loadGame(final File file) {
        final LocalPlayer white = new LocalPlayer(true);
        final LocalPlayer black = new LocalPlayer(false);
        final GameModel game = new GameModelClassic(white, black);
        //setup view
        new ControllerImpl(white, black);
        game.loadGame(FileManagement.loadFromFile(file));
    }

    @Override
    public void createNewBlitzGame() {
        System.out.println("Creating a blitz game");
        final Player white = new MinMaxAIPlayer(true);
        final LocalPlayer black = new LocalPlayer(false);
        new BlitzGame(white, black, 300, 0);
        new ControllerImpl(null, black);
    }

    @Override
    public void setMode(boolean mode) {
        System.out.println("Mode is now" + mode);
        this.mode = mode;    
    }

    @Override
    public void setNew(File gameFile) {
        System.out.println("File is now" + gameFile);
        this.gameFile = gameFile;
    }

    @Override
    public void setColor(boolean color) {
        System.out.println("Color is now" + color);
        this.localColor = color;
    }

    @Override
    public void setIA(int ia) {
        System.out.println("IA is now" + ia);
        this.IAtype = ia;
    }
}
