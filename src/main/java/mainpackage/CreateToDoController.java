package mainpackage;

import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.awt.*;


public class CreateToDoController {

    private static final Logger logger = LogManager.getLogger(CreateToDoController.class);

    @FXML
    private HBox hbRep;

    @FXML
    private HBox hbInterval;

    @FXML
    private HBox hbIntervalI;

    @FXML
    public void showRepetitionsAndInterval() {
        logger.info("Showing hidden elements");
        hbRep.setVisible(true);
        hbInterval.setVisible(true);
    }

    @FXML
    public void showIndividualInterval() {
        logger.info("Showing hidden individual elements");
        hbIntervalI.setVisible(true);
    }

    @FXML
    public void hideRepetitionsAndInterval() {
        logger.info("Hiding all elements");
        hbRep.setVisible(false);
        hbInterval.setVisible(false);
        hbIntervalI.setVisible(false);
    }

    @FXML
    public void hideIndividualInterval() {
        logger.info("Hiding individual elements");
        hbIntervalI.setVisible(false);
    }





}
