package GraphicUserInterface;

import Exceptions.InvalidDueDateException;
import Management.ToDoListManager;
import Model.IToDo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.fxml.FXMLLoader;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.net.URL;

/**
 * Der SingleToDoController ist für die Steuerung und Darstellung eines einzelnen ToDo-Elements in der GUI verantwortlich.
 * Er ermöglicht das Anzeigen, Bearbeiten, Entfernen und Aktualisieren des Status eines ToDos.
 */
public class SingleToDoController {


    @FXML
    private CheckBox cbToDo;

    @FXML
    private Circle ciPriority;

    @FXML
    private Label lRemainingDays;


    private ToDoListManager manager = ToDoListManager.getInstance();

    private static final Logger log = LogManager.getLogger(SingleToDoController.class);

    /**
     * Initialisiert die UI-Elemente eines ToDos und setzt dessen Eigenschaften (Name, Priorität, Status, Tage übrig).
     * @param toDo Das ToDo-Objekt, das in der UI angezeigt werden soll.
     */
    public void setToDo(IToDo toDo){
        log.info("Setting values for " + toDo);
        cbToDo.setText(toDo.getName());
        switch (toDo.getPriority()){
            case HIGH -> ciPriority.setFill(Color.rgb(237,106,106));
            case MEDIUM -> ciPriority.setFill(Color.rgb(244,232,115));
            case LOW -> ciPriority.setFill(Color.rgb(188,247,121));
            case NEUTRAL -> ciPriority.setVisible(false);
        }

        if(toDo.isCompleted()){
            cbToDo.setSelected(true);
        }
        try {
            lRemainingDays.setText("Tage übrig: " + toDo.getRemainingDays());
        } catch (InvalidDueDateException e) {

            lRemainingDays.setVisible(false);
        }

    }

    /**
     * Ermittelt das mit einem Event verknüpfte ToDo-Objekt.
     *
     * @param event Das auslösende Ereignis, z.B. ein Button-Klick.
     * @return Das zugehörige ToDo-Objekt oder null, falls keines gefunden wird.
     * @throws RuntimeException Falls kein ToDo-Objekt gefunden wird.
     */
    public IToDo getToDo(ActionEvent event){

        try {
            // Startpunkt ist Quelle des Ereignisses (z.B. Button)
            Node node = (Node) event.getSource();

            // Durchlaufe die Elternhierarchie, bis eine Komponente mit UserData gefunden wird
            while (node != null) {
                if (node.getUserData() instanceof IToDo) {
                    IToDo currentToDo = (IToDo) node.getUserData();
                    return currentToDo; // ToDo-Objekt gefunden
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

    /**
     * Entfernt das mit dem Event verknüpfte ToDo-Objekt aus der ToDo-Liste.
     *
     * @param event Das auslösende Ereignis, hier ein Klick auf den X-Button.
     */
    public void removeToDo(ActionEvent event){
        IToDo toDo = getToDo(event);
        manager.removeToDo(toDo);
    }

    /**
     * Wird aufgerufen, wenn die CheckBox eines ToDos angeklickt wird.
     * Markiert das ToDo entweder als abgeschlossen oder setzt es auf unerledigt.
     *
     * @param event Das auslösende Ereignis, hier Klick auf die CheckBox.
     */
    public void clickToDoCheckBox(ActionEvent event){
       IToDo toDo = getToDo(event);

        if(cbToDo.isSelected()){
            manager.completeToDo(toDo);
        } else {
            manager.uncompleteToDo(toDo);
        }

    }

    /**
     * Öffnet das Bearbeitungsfenster für ein bestehendes ToDo.
     * Das ausgewählte ToDo wird entfernt und kann nicht wiederhergestellt werden
     * und die Daten werden im neuen Fenster vorinitialisiert.
     * Das Bearbeitungsfenster ist ein separates Fenster, dass nach dem Klick auf "Fertig" manuell mit dem schließen Button
     * des Systems geschlossen werden muss.
     *
     * @param event Das auslösende Ereignis, hier Klick auf Ändern-Button.
     * @throws IOException Falls die FXML-Datei für das Bearbeitungsfenster nicht geladen werden kann.
     */
    public void editToDo(ActionEvent event) throws IOException {

        IToDo toDo = getToDo(event);
        URL fxmlFileUrl = getClass().getClassLoader().getResource("createToDo.fxml");
        FXMLLoader fxmlLoader = new FXMLLoader(fxmlFileUrl);
        Parent root;
        try {
            log.info("Loading Editingwindow");
            //Laden des neuen Fensters
            root = fxmlLoader.load();
            CreateToDoController controller = fxmlLoader.getController();
            controller.setDefaultsForEditedToDo(toDo);
            Stage stage = new Stage();
            stage.setTitle("ToDo bearbeiten");
            stage.setScene(new Scene(root, 800, 600));
            stage.show();
            //Entfernt altes ToDo
           manager.removeToDo(toDo);
        } catch (IOException e) {
            log.error(e);
            throw new RuntimeException(e);
        }

    }

    }



