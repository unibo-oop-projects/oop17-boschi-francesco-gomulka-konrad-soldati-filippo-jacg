package justAnotherChessGame.view;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;

public abstract class MenuContainer extends VBox {
    protected List<Line> list;
    
    public MenuContainer(final MenuLine... items) {
        int number = items.length;           
        list = new ArrayList<Line>();          
        //add one separator for each menuitem
        for(int i = 0; i < number; i++) {
            list.add(createSeperator());
        }
        //add the first separator
        list.add(createSeperator());
        //now add all the separator to the view
        getChildren().add(list.get(list.size() - 1));
        int index = 0;
        for (final MenuLine item : items) {
            getChildren().addAll(item, list.get(index++));
        }
    }
    
    private Line createSeperator() {
        final Line sep = new Line();
        sep.setStroke(Color.rgb(188, 202, 224));
        sep.setStrokeWidth(2);
        return sep;
    }
    
    public abstract void resize();
}
