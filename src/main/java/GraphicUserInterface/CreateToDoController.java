package GraphicUserInterface;


import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import Management.ToDoListManager;
import Model.IToDo;
import Model.Priority;
import Model.ToDoFactory;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.util.Callback;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;


public class CreateToDoController {

    @FXML
    private Label lError;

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


        //Einschränkungen für den Datepicker festlegen
        dpDate.setDayCellFactory(new Callback<DatePicker, DateCell>() {
            @Override
            public DateCell call(DatePicker dpDate) {
                return new DateCell() { //Datecell Instanz wird zurückgegeben, d.h. ein einzelnes Datum

                    //wird jedes Mal aufgerufen, wenn neue Zelle im Kalender aktualisiert wird
                    @Override
                    public void updateItem(LocalDate item, boolean empty) {
                        //Standard-Logik wird nicht überschrieben
                        super.updateItem(item, empty);

                        // Vergangene Daten deaktivieren
                        if (item.isBefore(LocalDate.now())) {
                            setDisable(true); //nicht auswählbar
                            setStyle("-fx-background-color: #FFDE4D;"); // Gelb eingefärbt
                        }
                    }
                };
            }
        });

        // Daten an die ComboBox binden
        cbListen.getItems().addAll(currentMap.keySet());


    }

    /**
     * Holt die Anzahl an Wiederholungen aus der GUI. Wenn keine gültige Wiederholungsanzahl vorhanden ist, wird
     * der User darauf aufmerksam gemacht und kann den Fehler korrigieren.
     * @return repetitions, die Wiederholungsanzahl
     * @throws InvalidRepetitionsException wird geworfen, wenn die repetitions < 1 oder keine Zahl sind.
     */
    private int getRepetitionsFromUI() throws InvalidRepetitionsException {
        if (!tbRep.isSelected()) {
            try {
                if ( tfRep.getText().isEmpty() || Integer.parseInt(tfRep.getText()) < 1) {
                    throw new InvalidRepetitionsException("Repetitions must be at least one.");
                }
                int repetitions = Integer.parseInt(tfRep.getText()); //Erst danach deklariert, damit leere Felder nicht geparsed werden
                return repetitions;
            } catch (InvalidRepetitionsException e) {
                lError.setText("Fehler: Wiederholungen müssen eine ganze Zahl sein und mindestens 1 betragen.");
                tfRep.requestFocus();
                throw new InvalidRepetitionsException("Invalid repetitions input.");
            }
        }
        return 1; // Standardwert
    }

    /**
     * Holt den Wert des Intervalls aus der GUI. Wenn kein gültiger Intervall vorhanden ist, wird
     * der User darauf aufmerksam gemacht und kann den Fehler korrigieren.
     * @return interval Abstände zwischen Wiederholungen des ToDos
     * @throws IllegalArgumentException wird geworfen, wenn der Intervall < 1 oder keine Zahl ist.
     */
    private int getIntervalFromUi() {
        //täglicher Intervall
        if(!tbRep.isSelected()) {
        if (tbIntervalT.isSelected()) {
            return 1;
        } else if (tbIntervalW.isSelected()) {
            return 7; //wöchentlicher Intervall
        } else {
            try {
                if (tfInterval.getText().isEmpty() || Integer.parseInt(tfInterval.getText()) < 1) {
                    throw new IllegalArgumentException("Interval must be at least one.");
                }
                int interval = Integer.parseInt(tfInterval.getText()); // wie bei repetitions erst Prüfung, ob Textfeld leer ist, dann Deklaration
                return interval;
            } catch (IllegalArgumentException e) {
                // User auf Fehler aufmerksam machen
                lError.setText("Fehler: Intervall muss eine ganze Zahl sein und mindestens 1 betragen.");
                tfInterval.requestFocus();
                log.error("Invalid interval input.");
                throw new IllegalArgumentException("Invalid interval input.");

            }
        }
        } else {
            return 1;
        }
    }

    private Priority getPriorityFromUI() {
        if (tbPrioL.isSelected()) {
            return Priority.LOW;
        } else if (tbPrioM.isSelected()) {
            return Priority.MEDIUM;
        } else if (tbPrioH.isSelected()) {
            return Priority.HIGH;
        }
        return Priority.NEUTRAL; // Standardwert
    }

    public IToDo getToDo(ActionEvent event){

        try {
            // Startpunkt ist Quelle des Ereignisses (z.B. Button)
            Node node = (Node) event.getSource();

            // Durchlaufe die Elternhierarchie, bis eine Komponente mit UserData gefunden wird
            while (node != null) {
                if (node.getUserData() instanceof IToDo) {
                    return (IToDo) node.getUserData(); // ToDo-Objekt gefunden
                }
                node = node.getParent(); // Gehe zur übergeordneten Komponente
            }
        } catch (Exception e) {
            log.error("No ToDo Object found");
            /*
            Keine anderen Maßnahmen werden ergriffen, da diese Methode nur auf Buttons o.ä. aufgerufen wird
            die mit Sicherheit ein ToDo-Objekt hinterlegt haben.
             */
            throw new RuntimeException(e);
        }

        return null;
    }

    @FXML
    public void createNewToDo(ActionEvent event) throws InvalidRepetitionsException {

        try {
            log.info("Creating New To Do");
            String name = tfName.getText();
            int repetitions = getRepetitionsFromUI();
            int interval = getIntervalFromUi();
            Priority priority = getPriorityFromUI();
            LocalDate date;
            IToDo toDo;
            String toDoListName;

            if (name.isEmpty()) {
                lError.setText("Fehler: Der Name darf nicht leer sein.");
                tfName.requestFocus();
                return; // Abbrechen, wenn der Name leer ist
            }

            //Wird immer auf "Alle" Liste gespeichert, auch wenn keine Liste ausgewählt ist
            if(cbListen.getValue()==null){
                toDoListName= "Alle";
            } else {
                toDoListName = cbListen.getValue().toString();
            }


            date = dpDate.getValue();
            //Entscheidung ob ToDo mit Datum oder ohne erstellt wird
            if(date == null) {
                toDo = ToDoFactory.createToDo(name, repetitions, priority, interval);
            } else {
                toDo = ToDoFactory.createToDoWithDueDate(name, repetitions, priority, date, interval);
            }
            //Hinzufügen des ToDos
            manager.addToDoMap(toDoListName, toDo);
            SceneSwitcher.getInstance().switchScene(SceneSwitcher.mainPage, "Startseite");
        } catch (IllegalArgumentException e) {
            log.warn("To-Do Creation terminated: Invalid Input.");
        }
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

    @FXML
    public void quit(ActionEvent event){
        SceneSwitcher.getInstance().switchScene(SceneSwitcher.mainPage, "Startseite");
    }

    @FXML
    public void setDefaultsForEditedToDo(IToDo todo){
        tfName.setText(todo.getName());
        if(todo.getRepetitions()==1){
            tbRep.setSelected(true);
        } else {
            tfRep.setText(Integer.toString(todo.getRepetitions()));
            if(todo.getInterval()==1){
                tbIntervalT.setSelected(true);
            } else if(todo.getInterval()==7){
                tbIntervalW.setSelected(true);
            } else {
                tfInterval.setText(Integer.toString(todo.getInterval()));
            }
        }
        if(todo.getPriority()==Priority.LOW){
            tbPrioL.setSelected(true);
        } else if(todo.getPriority()==Priority.MEDIUM){
            tbPrioM.setSelected(true);
        } else if(todo.getPriority()==Priority.HIGH){
            tbPrioH.setSelected(true);
        } else {
            tbPrioN.setSelected(true);
        }

        if(todo.getDueDate()==null || todo.getDueDate().isBefore(LocalDate.now())){
            //empty
        } else {
            dpDate.setValue(todo.getDueDate());
        }
    }




}
