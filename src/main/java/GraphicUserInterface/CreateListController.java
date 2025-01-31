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

/**
 * Diese Klasse enthält alle Methoden, die auf der CreateList-Seite ausgelöst werden.
 */
public class CreateListController {

    @FXML
    private TextField tfName;


    @FXML
    private Label lError;

    private ToDoListManager manager = ToDoListManager.getInstance();

    private static final Logger log = LogManager.getLogger(CreateToDoController.class);

    /**
     * Diese Methode fügt eine neue Liste zur Map hinzu, mit dem Key der im Textfeld angegeben wird.
     * @param event Das auslösende Event, hier der Klick auf den Fertig-Button.
     */
    @FXML
    public void createList(ActionEvent event){
        String name = tfName.getText();
        if (name.isEmpty()) {
            lError.setText("Fehler: Der Name darf nicht leer sein.");
            tfName.requestFocus();
            log.error("Name cannot be empty.");
            return; // Abbrechen, wenn der Name leer ist
        }
        log.info("Creating List with name: " + name);
        manager.addKey(name);
        SceneSwitcher.getInstance().switchScene(SceneSwitcher.mainPage, "Startseite");
    }

    /**
     * Wechselt zurück auf die Startseite.
     * @param event Das auslösende Event, hier der Klick auf den Zurück-Knopf.
     */
    @FXML
    public void quit(ActionEvent event){
        SceneSwitcher.getInstance().switchScene(SceneSwitcher.mainPage, "Startseite");
    }

}
