package justAnotherChessGame.view;

import justAnotherChessGame.model.Main;

public class MainMenuContainer extends MenuContainer {
    private int marker;

    public MainMenuContainer(int marker, final MenuLine... items) {
        super(items);
        this.marker = marker;
    }

    @Override
    public void resize() {
        //there are 3 types of container, and for each type the resize values are different.
        this.list.forEach(e->{
            if(this.marker == 1) {
                e.setEndX(Main.getStageWidth() * 0.2);
                this.setTranslateX(Main.getStageWidth() * 0.15);
                this.setTranslateY(Main.getStageHeight() * 0.4);
            } else if(this.marker == 2) {
                e.setEndX(Main.getStageWidth() * 0.15);
                this.setTranslateX(Main.getStageWidth() * 0.38);
                this.setTranslateY(Main.getStageHeight() * 0.4);
            } else {
                e.setEndX(Main.getStageWidth() * 0.15);
                this.setTranslateX(Main.getStageWidth() * 0.56);
                this.setTranslateY(Main.getStageHeight() * 0.4);
            }
        });

    }

}
