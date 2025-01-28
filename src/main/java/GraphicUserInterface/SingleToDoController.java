package GraphicUserInterface;

import Exceptions.InvalidDueDateException;
import Exceptions.InvalidRepetitionsException;
import Management.ToDoListManager;
import Model.IToDo;
import Model.ToDoFactory;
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


public class SingleToDoController {


    @FXML
    private CheckBox cbToDo;

    @FXML
    private Circle ciPriority;

    @FXML
    private Label lRemainingDays;

    @FXML
    private Button bDelete;

    @FXML
    private Button bEdit;

    private IToDo currentToDo;

    private static final Logger log = LogManager.getLogger(SingleToDoController.class);

    public void setToDo(IToDo toDo){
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
            lRemainingDays.setText("Tage übrig: " + Long.toString(toDo.getRemainingDays()));
        } catch (InvalidDueDateException e) {

            lRemainingDays.setVisible(false);
        }

    }

    public IToDo getToDo(ActionEvent event){

        try {
            // Startpunkt ist Quelle des Ereignisses (z.B. Button)
            Node node = (Node) event.getSource();

            // Durchlaufe die Elternhierarchie, bis eine Komponente mit UserData gefunden wird
            while (node != null) {
                if (node.getUserData() instanceof IToDo) {
                    currentToDo = (IToDo) node.getUserData();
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

    public void removeToDo(ActionEvent event){
        IToDo toDo = getToDo(event);
        ToDoListManager.getInstance().removeToDo(toDo);
    }

    public void clickToDoCheckBox(ActionEvent event){
       IToDo toDo = getToDo(event);

        if(cbToDo.isSelected()){
            ToDoListManager.getInstance().completeTodo(toDo);
        }

        if(!cbToDo.isSelected()){
            ToDoListManager.getInstance().uncompleteTodo(toDo);
        }

    }

    public void editToDo(ActionEvent event) throws IOException {

        IToDo toDo = getToDo(event);
        URL fxmlFileUrl = getClass().getClassLoader().getResource("createToDo.fxml");
        FXMLLoader fxmlLoader = new FXMLLoader(fxmlFileUrl);
        Parent root;
        try {
            root = fxmlLoader.load(); // hier war der Fehler: Objects.requireNonNull(fxmlFileUrl) hat zu (wahrscheinlich) mehrfachen laden geführt
            CreateToDoController controller = fxmlLoader.getController();
            controller.setDefaultsForEditedToDo(toDo);
            //SceneSwitcher.getInstance().switchScene(, "ToDo bearbeiten");
            Stage stage = new Stage();
            stage.setTitle("ToDo bearbeiten");
            stage.setScene(new Scene(root, 800, 600));
            stage.show();
            ToDoListManager.getInstance().removeToDo(toDo);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    }



