package justAnotherChessGame.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import justAnotherChessGame.model.Main;

public class GameMenuView extends ListView<String>{
    private ObservableList<String> menuItems;
    
    public GameMenuView() {
        menuItems = FXCollections.observableArrayList();
        initializeList();
    }
    
    private void initializeList() {
        menuItems.add("Save");
        menuItems.add("Remove Sound");
        menuItems.add("Back");
        
        this.setCellFactory(listview -> new ListCell<String>() {
            @Override
            protected void updateItem(String name, boolean empty) {
                super.updateItem(name, empty);
                if (empty) {
                    setText(null);
                } else {                  
                    double dim = Math.min(Main.getStageHeight(), Main.getStageWidth()) * 0.4 / GameView.ROW_LENGTH;
                    setText(name);
                }
            }
        });
        
        //binding listview to its elements
        this.setItems(menuItems);
        
    }
}
