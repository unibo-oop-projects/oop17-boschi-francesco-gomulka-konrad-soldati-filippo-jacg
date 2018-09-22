package justAnotherChessGame.view;

import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import justAnotherChessGame.model.Main;

public class MainMenuLine extends MenuLine {

    private boolean flag;

    public MainMenuLine(String name, boolean flag) {
        super(name);
        this.flag = flag;
    }

    @Override
    public void resize() {
      //there are 2 types of lines, and for each type the resize values are different.
        if(this.flag) {
            this.bg.setWidth(Main.getStageWidth() * 0.2);
            this.bg.setHeight(Main.getStageHeight() * 0.04);
        } else {
            this.bg.setWidth(Main.getStageWidth() * 0.15);
            this.bg.setHeight(Main.getStageHeight() * 0.04);
        }
        this.text.setFont(Font.font("November", FontWeight.SEMI_BOLD, Main.getStageHeight() * 0.025));
    }

}
