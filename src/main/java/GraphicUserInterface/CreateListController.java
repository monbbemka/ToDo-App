package GraphicUserInterface;

import Management.ToDoListManager;
import Model.IToDo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CreateListController {

    @FXML
    private TextField tfName;

    @FXML
    private Button bDone;

    private ToDoListManager manager = ToDoListManager.getInstance();

    private static final Logger log = LogManager.getLogger(CreateToDoController.class);

    @FXML
    public void createList(ActionEvent event){
        String name = tfName.getText();
        log.info("Creating List with name: " + name);
        manager.addKey(name);
        SceneSwitcher.getInstance().switchScene(SceneSwitcher.mainPage, "Startseite");
    }

    @FXML
    public void quit(ActionEvent event){
        SceneSwitcher.getInstance().switchScene(SceneSwitcher.mainPage, "Startseite");
    }

}
