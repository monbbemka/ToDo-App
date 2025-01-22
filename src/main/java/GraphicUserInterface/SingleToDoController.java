package GraphicUserInterface;

import Model.IToDo;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import org.apache.logging.log4j.core.pattern.AbstractStyleNameConverter;

import static javafx.scene.paint.Paint.*;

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

    @FXML
    public void setToDo(IToDo toDo){
        cbToDo.setText(toDo.getName());
        switch (toDo.getPriority()){
            case HIGH -> ciPriority.setFill(Color.rgb(237,106,106));
            case MEDIUM -> ciPriority.setFill(Color.rgb(244,232,115));
            case LOW -> ciPriority.setFill(Color.rgb(188,247,121));
            case NEUTRAL -> ciPriority.setVisible(false);
        }
        lRemainingDays.setText(Long.toString(toDo.getRemainingDays()));
    }



}
