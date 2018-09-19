package justAnotherChessGame.view;

import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import justAnotherChessGame.model.Main;

public class GameMenuLine extends MenuLine {

    public GameMenuLine(String name) {
        super(name);
    }

    //TODO:CHANGE THE RESIZE VALUES
    @Override
    public void resize() {
        this.bg.setWidth(Main.getStageWidth() * 0.25);
        this.bg.setHeight(Main.getStageHeight() * 0.04);
        this.text.setFont(Font.font("November", FontWeight.SEMI_BOLD, Main.getStageHeight() * 0.025));
    }

}
