package GraphicUserInterface;

import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import Management.ToDoListManager;
import Model.IToDo;
import Model.Priority;
import Model.ToDoFactory;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;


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

    private ToDoListManager manager = ToDoListManager.getInstance();

    private Map<String, List<IToDo>> currentMap = manager.getMap();

    private static final Logger log = LogManager.getLogger(CreateToDoController.class);


    //ToDo: Vielleicht Anpassung bei ToDo-Bearbeitung nötig, damit dass bisherige Datum angezeigt wird
    public void initialize() {
        log.info("Initializing Datepicker");
        // Standard-Datum für DatePicker
        dpDate.setValue(LocalDate.now());

        // Daten an die ComboBox binden
        cbListen.getItems().addAll(currentMap.keySet());


    }

    public void createNewToDo(ActionEvent event) throws InvalidRepetitionsException, InvalidDueDateException {
        log.info("Creating New To Do");
        String name = tfName.getText();
        int repetitions = 1;
        int interval = 1;
        Priority priority;
        LocalDate date;
        IToDo toDo;
        if(!tbRep.isSelected()){
            repetitions = Integer.parseInt(tfRep.getText());
            if(tbIntervalT.isSelected()){
                interval = 1;
            } else if(tbIntervalW.isSelected()){
                interval = 7;
            } else {
                interval = Integer.parseInt(tfInterval.getText());
            }
        }
        if(tbPrioL.isSelected()){
            priority = Priority.LOW;
        } else if(tbPrioM.isSelected()){
            priority = Priority.MEDIUM;
        } else if(tbPrioH.isSelected()){
            priority = Priority.HIGH;
        } else {
            priority = Priority.NEUTRAL;
        }
        date = dpDate.getValue();

        if(date == null) {
            toDo = ToDoFactory.createToDo(name, repetitions, priority, interval);
        } else {
            toDo = ToDoFactory.createToDoWithDueDate(name, repetitions, priority, date, interval);
        }
        manager.addToDoMap(cbListen.getValue().toString(), toDo);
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
