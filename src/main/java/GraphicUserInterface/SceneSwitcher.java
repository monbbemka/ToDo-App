package GraphicUserInterface;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

/**
 * Die Klasse SceneSwitcher ist ein Singleton, der für das Wechseln zwischen verschiedenen Szenen in der Anwendung zuständig ist.
 * Sie lädt FXML-Dateien und setzt die entsprechende Szene als primaryStage.
 */
public class SceneSwitcher {

    private static final Logger log = LogManager.getLogger(SceneSwitcher.class);

    private Stage primaryStage;
    private static SceneSwitcher instance;

    public static final String mainPage = "mainPage.fxml";
    public static final String createToDoPage = "createToDo.fxml";
    public static final String createListPage = "createList.fxml";

    /**
     * Privater Konstruktor, um eine direkte Instanziierung zu verhindern.
     */
    private SceneSwitcher(){}

    /**
     * Wechselt die aktuelle Szene zur angegebenen FXML-Datei und setzt den Titel des Fensters.
     *
     * @param scene Der Name der FXML-Datei, die geladen werden soll.
     * @param title Der Titel, der für das Fenster gesetzt werden soll.
     * @throws RuntimeException Wird geworfen, falls die FXML-Datei nicht geladen werden kann.
     */
    public void switchScene(String scene, String title){
        try {
            URL fxmlFileUrl = getClass().getClassLoader().getResource(scene);
            Parent root = FXMLLoader.load(Objects.requireNonNull(fxmlFileUrl));
            primaryStage.setTitle(title);
            primaryStage.setScene(new Scene(root, 600, 400));
            primaryStage.show();
            log.info("Switched to " + scene);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    /**
     * Gibt die Singleton-Instanz des SceneSwitcher zurück.
     * Falls noch keine Instanz existiert, wird eine neue erstellt.
     *
     * @return Die Singleton-Instanz von SceneSwitcher.
     */
    public static SceneSwitcher getInstance(){
        if (instance == null){
            instance = new SceneSwitcher();
        }
        return instance;
    }

    /**
     * Setzt die primaryStage der Anwendung.
     *
     * @param primaryStage Die Hauptbühne, auf der die Szenen angezeigt werden.
     */
    public void setPrimaryStage(Stage primaryStage) {
        log.info("set PrimaryStage to " + primaryStage);
        this.primaryStage = primaryStage;
    }
}


