package GraphicUserInterface;

import Model.IToDo;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventType;
import javafx.scene.Scene;


import java.time.LocalDate;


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


    private static final Logger log = LogManager.getLogger(CreateToDoController.class);

    // ObservableList mit Daten
    private final ObservableList<String> items = FXCollections.observableArrayList("Alle");

    //ToDo: Vielleicht Anpassung bei ToDo-Bearbeitung nötig, damit dass bisherige Datum angezeigt wird
    public void initialize() {
        //cbListen.getItems().add()
        // Daten an die ComboBox binden
        cbListen.setItems(items);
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



}
