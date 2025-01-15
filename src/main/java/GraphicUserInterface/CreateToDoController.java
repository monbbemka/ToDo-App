package GraphicUserInterface;

import Model.IToDo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;


public class CreateToDoController {

    @FXML
    private ComboBox cbListen;

    @FXML
    private DatePicker dpDate;

    @FXML
    private TextField tfName;

    @FXML
    private ToggleButton tbRep;

    @FXML
    private TextField tfRep;

    @FXML
    private ToggleButton tbIntervalT;

    @FXML
    private ToggleButton tbIntervalW;

    @FXML
    private TextField tfInterval;

    @FXML
    private ToggleButton tbPrioN;

    @FXML
    private ToggleButton tbPrioL;

    @FXML
    private ToggleButton tbPrioM;

    @FXML
    private ToggleButton tbPrioH;

    @FXML
    private Button bDone;

    @FXML
    private TitledPane tpIndividualRepetitions;

    @FXML
    private TitledPane tpIndividualIntervall;




    private static final Logger log = LogManager.getLogger(CreateToDoController.class);

    // ObservableList mit Daten
    private final ObservableList<String> items = FXCollections.observableArrayList("Allgemein");

    //ToDo: Vielleicht Anpassung bei ToDo-Bearbeitung nötig, damit dass bisherige Datum angezeigt wird
    public void initialize() {
        log.info("Initializing Datepicker");
        // Standard-Datum für DatePicker
        dpDate.setValue(LocalDate.now());

        //cbListen.getItems().add()
        // Daten an die ComboBox binden
        cbListen.setItems(items);
        // Standardwert setzen
        cbListen.setValue("Allgemein");
    }

    public void createNewToDo(ActionEvent event) {
        log.info("Creating New To Do");
        String name = tfName.getText();
        String rep = dpDate.getValue().toString();
        String interval = tfInterval.getText();
        IToDo temp = null;
        //ToDoListManager.getInstance().addToDoMap(temp);
        SceneSwitcher.getInstance().switchScene(SceneSwitcher.mainPage, "Startseite");
    }

    @FXML
    public void deselectButton(MouseEvent event) {
        log.info("Deselect Button");
        if (tbRep.isSelected()) {
            tbRep.setSelected(false);
        }
        if (tbIntervalT.isSelected()) {
            tbIntervalT.setSelected(false);
        }
        if (tbIntervalW.isSelected()) {
            tbIntervalW.setSelected(false);
        }

    }

    @FXML
    public void deselectAccordion(ActionEvent event) {
        log.info("Deselect Accordion");
        if (tbRep.isSelected()) {
            tpIndividualRepetitions.setExpanded(false);
        }
        if (tbIntervalT.isSelected() || tbIntervalW.isSelected()) {
            tpIndividualIntervall.setExpanded(false);
        }
    }






}
