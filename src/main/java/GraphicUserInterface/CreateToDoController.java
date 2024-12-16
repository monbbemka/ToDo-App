package GraphicUserInterface;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.layout.HBox;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;


public class CreateToDoController {

    @FXML
    private HBox hbRep;

    @FXML
    private HBox hbInterval;

    @FXML
    private HBox hbIntervalI;

    @FXML
    private DatePicker dpDate;

    private static final Logger log = LogManager.getLogger(CreateToDoController.class);

    @FXML
    public void showRepetitionsAndInterval() {
        log.info("Showing hidden elements");
        hbRep.setVisible(true);
        hbInterval.setVisible(true);
    }

    @FXML
    public void showIndividualInterval() {
        log.info("Showing hidden individual elements");
        hbIntervalI.setVisible(true);
    }

    @FXML
    public void hideRepetitionsAndInterval() {
        log.info("Hiding all elements");
        hbRep.setVisible(false);
        hbInterval.setVisible(false);
        hbIntervalI.setVisible(false);
    }

    @FXML
    public void hideIndividualInterval() {
        log.info("Hiding individual elements");
        hbIntervalI.setVisible(false);
    }

    //ToDo: Vielleicht Anpassung bei ToDo-Bearbeitung nötig, damit dass bisherige Datum angezeigt wird
    public void initialize() {
        log.info("Initializing Datepicker");
        // Standard-Datum für DatePicker
        dpDate.setValue(LocalDate.now());
    }




}
