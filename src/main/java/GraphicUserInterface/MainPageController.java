package GraphicUserInterface;

import Management.ToDoListManager;
import Model.IToDo;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventType;
import javafx.scene.Scene;


import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;


public class MainPageController {

    @FXML
    private ComboBox cbListen;

    @FXML
    private Button bAddToDo;

    @FXML
    private Button bAddList;

    @FXML
    private ChoiceBox chobSort;

    @FXML
    private VBox vbToDoList;

    private List<IToDo> sortedList;

    private ToDoListManager manager = ToDoListManager.getInstance();

    private Map<String, List<IToDo>> currentMap;

    private static final Logger log = LogManager.getLogger(MainPageController.class);

    public void initialize() {

        currentMap = manager.getMap();

        // Daten an die ComboBox binden
        cbListen.getItems().addAll(currentMap.keySet());

        // Standardwert setzen
        cbListen.setValue("Alle");

        chobSort.getItems().addAll("Priorität", "Fälligkeit");

    }

    @FXML
    public void createToDo(ActionEvent event) {
        log.info("Creating ToDo");
        SceneSwitcher.getInstance().switchScene(SceneSwitcher.createToDoPage, "ToDo erstellen");
    }


    @FXML
    public void createList(ActionEvent event) {
        log.info("Creating List");
        SceneSwitcher.getInstance().switchScene(SceneSwitcher.createListPage, "Liste erstellen");
    }

    @FXML
    public void load(ActionEvent event) throws MalformedURLException {
        log.info("Loading");

        List<IToDo> listToShow;
        // Vor dem Hinzufügen neuer Elemente alle bisherigen entfernen
        vbToDoList.getChildren().clear();


        if(chobSort.getValue()!= null){
            sort(event);
            listToShow = sortedList;
        } else {
            //SD start
            listToShow = manager.getTodosByName(cbListen.getValue().toString());
            //SD end
        }
        for(IToDo toDo : listToShow) {
            URL fxmlFileUrl = getClass().getClassLoader().getResource("singleToDo.fxml");
            FXMLLoader fxmlLoader = new FXMLLoader(fxmlFileUrl);
            Parent root;
            try {
                root = fxmlLoader.load(); // hier war der Fehler: Objects.requireNonNull(fxmlFileUrl) hat zu (wahrscheinlich) mehrfachen laden geführt
                SingleToDoController controller = fxmlLoader.getController();
                controller.setToDo(toDo);
                vbToDoList.getChildren().add(root);

                root.setUserData(toDo);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    public void sort(ActionEvent event){

        if(chobSort.getValue().toString().equals("Priorität")){
            sortedList = manager.sortPriority(manager.getTodosByName(cbListen.getValue().toString()));
        }
        if(chobSort.getValue().toString().equals("Fälligkeit")){
           sortedList = manager.sortDueDate(manager.getTodosByName(cbListen.getValue().toString()));
        }

    }
}
