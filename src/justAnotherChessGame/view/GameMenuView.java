package justAnotherChessGame.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;

public class GameMenuView extends ListView<String>{
    private ObservableList<String> menuItems;

    public GameMenuView() {
        menuItems = FXCollections.observableArrayList();
        initializeList();
    }

    /**
     * Function used to inizialize the items of the menu list.
     */
    private void initializeList() {
        menuItems.add("Save");
        menuItems.add("Remove Sound");
        menuItems.add("Back");
        //set the type of the cells.
        this.setCellFactory(listview -> new ListCell<String>() {
            @Override
            protected void updateItem(String name, boolean empty) {
                super.updateItem(name, empty);
                if (empty) {
                    setText(null);
                } else {                  
                    setText(name);
                }
            }
        });
        //binding listview to its elements
        this.setItems(menuItems);
    }
}
