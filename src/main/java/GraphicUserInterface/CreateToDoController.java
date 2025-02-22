package GraphicUserInterface;

import Exceptions.InvalidRepetitionsException;
import Management.ToDoListManager;
import Model.IToDo;
import Model.Priority;
import Model.ToDoFactory;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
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

/**
 * Der CreateToDoController steuert die Erstellung und Bearbeitung von ToDo-Elementen.
 * Er verarbeitet Benutzereingaben, validiert diese und erstellt neue ToDos mit den angegebenen Eigenschaften.
 */
public class CreateToDoController {

    @FXML
    private Button bQuit;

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
    private ToggleButton tbDone;

    @FXML
    private TitledPane tpIndividualRepetitions;

    @FXML
    private TitledPane tpIndividualInterval;

    private ToDoListManager manager = ToDoListManager.getInstance();

    private Map<String, List<IToDo>> currentMap = manager.getMap();

    private static final Logger log = LogManager.getLogger(CreateToDoController.class);


    /**
     * Initialisiert den Datepicker und die ComboBox mit für die Auswahl der Liste.
     * Vergangene Daten im Datepicker werden deaktiviert und verfügbare Listen werden zur ComboBox hinzugefügt.
     */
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
                            setStyle("-fx-background-color: #d328a3;"); // Gelb eingefärbt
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
            } catch (InvalidRepetitionsException | NumberFormatException e) {
                lError.setText("Fehler: Wiederholungen müssen eine ganze Zahl sein und mindestens 1 betragen.");
                tfRep.requestFocus();
                throw new InvalidRepetitionsException("Invalid repetitions input.");
            }
        }
        return 1; // Standardwert
    }

    /**
     * Holt den Wert des Intervalls aus der GUI. Wenn kein gültiges Intervall vorhanden ist, wird
     * der User darauf aufmerksam gemacht und kann den Fehler korrigieren.
     * @return interval Abstände zwischen Wiederholungen des ToDos
     * @throws IllegalArgumentException wird geworfen, wenn der Intervall < 1 oder keine Zahl ist.
     */
    private int getIntervalFromUi() {
        //täglicher Intervall
        if(!tbRep.isSelected()) {
        if (tbIntervalT.isSelected()) {
            return 1; //tägliches Intervall
        } else if (tbIntervalW.isSelected()) {
            return 7; //wöchentliches Intervall
        } else {
            try {
                if (tfInterval.getText().isEmpty() || Integer.parseInt(tfInterval.getText()) < 1) {
                    log.error("Interval must be at least one");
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

    /**
     * Bestimmt die Priorität basierend auf der Benutzeroberfläche.
     *
     * @return Die gewählte Priorität.
     */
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


    /**
     * Erstellt ein neues ToDo mit den eingegebenen Werten und fügt es der gewählten Liste hinzu.
     *
     * @param event Das auslösende Ereignis.
     * @throws InvalidRepetitionsException Falls die Wiederholungsanzahl ungültig ist.
     */
    @FXML
    public void createNewToDo(ActionEvent event) throws InvalidRepetitionsException {

        try {
            log.info("Creating new ToDo");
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
            tbDone.setSelected(true);
            SceneSwitcher.getInstance().switchScene(SceneSwitcher.mainPage, "Startseite");
        } catch (IllegalArgumentException e) {
            log.error("To-Do Creation aborted: Invalid Input. Try again.");
        }
    }


    /**
     * Deselektiert Buttons, wenn andere geklickt werden.
     * Z.B. wenn der keine-Wiederholungen-Button ausgewählt ist, aber dann
     * das Accordion für die Wiederholungszahl geklickt wird, wird der keine-Wiederholungen-Button deselektiert.
     * Ebenso ist es bei dem Tägliches-Intervall-Button/ Wöchentliches-Intervall-Button, wenn das Accordion für
     * die individuelle Intervall-Bestimmung angeklickt wird.
     *
     * @param event Das auslösende Ereignis.
     */    @FXML
    public void deselectButton(MouseEvent event) {
        log.info("Deselect Button");

        //Keine-Wiederholungen-Button deselektiert
        if (tbRep.isSelected()) {
            tbRep.setSelected(false);
        }
        //Tägliches-Intervall-Button deselektiert
        if (tbIntervalT.isSelected()) {
            tbIntervalT.setSelected(false);
        }
        //Wöchentliches-Intervall-Button deselektiert
        if (tbIntervalW.isSelected()) {
            tbIntervalW.setSelected(false);
        }

    }

    /**
     * Gegenstück zu deselectButton(). Wenn die Buttons Keine-Wiederholungen/Tägliches-Intervall/
     * Wöchentliches-Intervall angeklickt werden, werden die Accordions eingeklappt.
     * @param event Das auslösende Event.
     */
    @FXML
    public void deselectAccordion(ActionEvent event) {
        log.info("Deselect Accordion");
        if (tbRep.isSelected()) {
            tpIndividualRepetitions.setExpanded(false);
        }
        if (tbIntervalT.isSelected() || tbIntervalW.isSelected()) {
            tpIndividualInterval.setExpanded(false);
        }
    }

    /**
     * Bricht die Erstellung eines ToDos ab und kehrt zur Hauptseite zurück.
     *
     * @param event Das auslösende Ereignis, hier Klick auf den Zurück-Button.
     */
    @FXML
    public void quit(ActionEvent event){
        SceneSwitcher.getInstance().switchScene(SceneSwitcher.mainPage, "Startseite");
    }

    /**
     * Setzt die Werte für ein zu bearbeitendes ToDo in der UI.
     * Setzt die Werte als Default ein, die zuvor bei dem ToDo ausgewählt waren, das bearbeitet werden soll.
     * @param toDo Das zu bearbeitende ToDo-Objekt.
     */
    @FXML
    public void setDefaultsForEditedToDo(IToDo toDo){
        //Setzen des Namens
        tfName.setText(toDo.getName());

        //Setzen von Repetitions und Intervall
        if(toDo.getRepetitions()==1){
            tbRep.setSelected(true);
        } else {
            tfRep.setText(Integer.toString(toDo.getRepetitions()));
            if(toDo.getInterval()==1){
                tbIntervalT.setSelected(true);
            } else if(toDo.getInterval()==7){
                tbIntervalW.setSelected(true);
            } else {
                tfInterval.setText(Integer.toString(toDo.getInterval()));
            }
        }
        //Setzen der Priorität
        if(toDo.getPriority()==Priority.LOW){
            tbPrioL.setSelected(true);
        } else if(toDo.getPriority()==Priority.MEDIUM){
            tbPrioM.setSelected(true);
        } else if(toDo.getPriority()==Priority.HIGH){
            tbPrioH.setSelected(true);
        } else {
            tbPrioN.setSelected(true);
        }

        //Prüft, ob es ein gültiges DueDate gibt
        if(toDo.getDueDate()!=null && !toDo.getDueDate().isBefore(LocalDate.now())){
            dpDate.setValue(toDo.getDueDate());
        }

        //Quit-Button wird unsichtbar, da man das Fenster über die Buttons an der Fensterleiste schließen muss
        bQuit.setVisible(false);

    }




}
