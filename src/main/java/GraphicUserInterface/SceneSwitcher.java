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

public class SceneSwitcher {

    private static final Logger log = LogManager.getLogger(SceneSwitcher.class);

    private Stage primaryStage;
    private static SceneSwitcher instance;

    public static final String mainPage = "mainPage.fxml";
    public static final String createToDoPage = "createToDo.fxml";
    public static final String createListPage = "createList.fxml";
    public static final String singleToDoPage = "singleToDo.fxml";

    private SceneSwitcher(){}

    public void switchScene(String scene, String title){
        try {
            URL fxmlFileUrl = getClass().getClassLoader().getResource(scene);
            Parent root = FXMLLoader.load(Objects.requireNonNull(fxmlFileUrl));
            primaryStage.setTitle(title);
            primaryStage.setScene(new Scene(root, 500, 350));
            primaryStage.show();
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public static SceneSwitcher getInstance(){
        if (instance == null){
            instance = new SceneSwitcher();
        }
        return instance;
    }

    public Scene getCurrentScene() {
        if (primaryStage != null) {
            return primaryStage.getScene();
        } else {
            log.warn("Primary stage is not set. Returning null.");
            return null;
        }
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public static void main(String[] args) {

    }
}


