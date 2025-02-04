package GraphicUserInterface;

import Management.ToDoListManager;
import Model.IToDo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.awt.*;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;

/**
 * Diese Klasse enthält alle Methoden die auf der Mainpage (mainPage.fxml) ausgelöst werden.
 */
public class MainPageController {

    @FXML
    private ComboBox cbListen;

    @FXML
    private ChoiceBox chobSort;

    @FXML
    private VBox vbToDoList;

    private List<IToDo> sortedList;

    private ToDoListManager manager = ToDoListManager.getInstance();

    private Map<String, List<IToDo>> currentMap;

    private static final Logger log = LogManager.getLogger(MainPageController.class);

    public void initialize() {
        log.info("Initialize MainPageController");
        currentMap = manager.getMap();

        // Daten an die ComboBox binden
        cbListen.getItems().addAll(currentMap.keySet());

        // Standardwert setzen
        cbListen.setValue("Alle");

        //Werte für die Sortiermöglichkeiten hinzufügen
        chobSort.getItems().addAll("Priorität", "Fälligkeit");

    }

    /**
     * Diese Methode leitet auf die CreateToDo-Seite weiter
     * @param event Klick auf den Button "Neues ToDo" (id=bAddToDo).
     */
    @FXML
    public void createToDo(ActionEvent event) {
        log.info("Creating ToDo");
        SceneSwitcher.getInstance().switchScene(SceneSwitcher.createToDoPage, "ToDo erstellen");
    }


    /**
     * Diese Methode leitet auf die CreateList-Seite weiter
     * @param event Klick auf den Button "Neue Liste" (id=bAddList).
     */
    @FXML
    public void createList(ActionEvent event) {
        log.info("Creating List");
        SceneSwitcher.getInstance().switchScene(SceneSwitcher.createListPage, "Liste erstellen");
    }

    /**
     * Lädt die ToDo-Elemente und zeigt sie in der Benutzeroberfläche an.
     * Die Methode überprüft zunächst, ob eine Sortierung ausgewählt wurde. Falls ja,
     * werden die ToDos entsprechend sortiert. Andernfalls wird die Liste basierend
     * auf dem ausgewählten Namen in der ChoiceBox aus dem Manager geladen. Anschließend werden alle
     * ToDos als GUI-Elemente (`singleToDo.fxml`) geladen und in die `vbToDoList`-VBox eingefügt.
     *
     * @param event Das auslösende ActionEvent (z.B. der Klick auf den Load-Button).
     * @throws MalformedURLException Falls die FXML-Datei-URL ungültig ist.
     */
    @FXML
    public void load(ActionEvent event) throws MalformedURLException {
        log.info("Loading");

        List<IToDo> listToShow;
        // Vor dem Hinzufügen neuer Elemente alle bisherigen entfernen
        vbToDoList.getChildren().clear();

        //Prüfen, ob eine Sortierung ausgewählt wurde
        if(chobSort.getValue()!= null){
            sort(event);
            listToShow = sortedList;
        } else {
            //Sequenzdiagramm Start
            listToShow = manager.getToDosByName(cbListen.getValue().toString());
            //Sequenzdiagramm Ende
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

                //ToDo an HBox binden
                root.setUserData(toDo);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Sortiert die angezeigten ToDos nach dem in der ChoiceBox ausgewählten Kriterium, entweder "Priorität" oder
     * "Fälligkeit".
     * @param event Das auslösende Event, hier eine Wahl in der Choicebox anklicken.
     */
    @FXML
    public void sort(ActionEvent event) throws MalformedURLException {

        //nach Priorität sortieren
        if(chobSort.getValue().toString().equals("Priorität")){
            log.info("Sorting by priority");
            sortedList = manager.sortPriority(manager.getToDosByName(cbListen.getValue().toString()));
        }

        //nach Fälligkeit sortieren
        if(chobSort.getValue().toString().equals("Fälligkeit")){
            log.info("Sorting by dueDate");
           sortedList = manager.sortDueDate(manager.getToDosByName(cbListen.getValue().toString()));
        }
    }
}
