package GraphicUserInterface;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.net.URL;
import java.util.Objects;

public class SingleToDoFxml extends Application {

    private static final Logger log = LogManager.getLogger(CreateToDoFxml.class);

    @Override
    public void start(Stage primaryStage) throws Exception{
        log.info("Starting application");
        URL fxmlFileUrl = getClass().getClassLoader().getResource("singleToDo.fxml");
        Parent root = FXMLLoader.load(Objects.requireNonNull(fxmlFileUrl));
        primaryStage.setTitle("Single To Do");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }

}
