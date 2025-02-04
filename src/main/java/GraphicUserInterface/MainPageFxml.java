package GraphicUserInterface;

import Model.ToDoReminderThread;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Objects;


import static javafx.application.Application.launch;

/**
 * Die Klasse MainPageFxml ist die Hauptklasse und lädt die Startseite unserer Anwendung und startet einen
 * ToDoReminderThread.
 */
public class MainPageFxml extends Application {

    private static final Logger log = LogManager.getLogger(GraphicUserInterface.MainPageFxml.class);

        @Override
        public void start(Stage primaryStage) throws Exception{
           SceneSwitcher.getInstance().setPrimaryStage(primaryStage);
           SceneSwitcher.getInstance().switchScene(SceneSwitcher.mainPage, "Startseite");

        }

    public static void main(String[] args) throws InterruptedException {
        log.info("Starting application");

        //Neuer Thread
        Thread reminderThread = new Thread(new ToDoReminderThread("Erledige deine Aufgaben!"));

        //Starten des Threads
        reminderThread.start();

        //Starten der Anwendung
        launch(args);



    }


}
