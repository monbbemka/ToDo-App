package GraphicUserInterface;

import Exceptions.InvalidDueDateException;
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

    public void setToDo(IToDo toDo){
        System.out.println("setting");
//        cbToDo.setText(toDo.getName());
//        switch (toDo.getPriority()){
//            case HIGH -> ciPriority.setFill(Color.rgb(237,106,106));
//            case MEDIUM -> ciPriority.setFill(Color.rgb(244,232,115));
//            case LOW -> ciPriority.setFill(Color.rgb(188,247,121));
//            case NEUTRAL -> ciPriority.setVisible(false);
//        }
//        try {
//            lRemainingDays.setText(Long.toString(toDo.getRemainingDays()));
//        } catch (InvalidDueDateException e) {
//
//            lRemainingDays.setVisible(false);
//        }
    }

    @FXML
    public void initialize() {
        System.out.printf("init");
        cbToDo.setSelected(true);
    }

}
