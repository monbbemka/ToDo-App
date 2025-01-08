package GraphicUserInterface;

import Model.IToDo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;


public class MainPageController {

    @FXML
    private ComboBox cbListen;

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
    }
}
