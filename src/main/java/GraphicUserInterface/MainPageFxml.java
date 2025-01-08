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

import static javafx.application.Application.launch;

public class MainPageFxml extends Application {


        private static final Logger log = LogManager.getLogger(GraphicUserInterface.CreateToDoFxml.class);

        @Override
        public void start(Stage primaryStage) throws Exception{
            log.info("Starting application");
            URL fxmlFileUrl = getClass().getClassLoader().getResource("mainPage.fxml");
            Parent root = FXMLLoader.load(Objects.requireNonNull(fxmlFileUrl));
            primaryStage.setTitle("Main Page");
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
        }


        public static void main(String[] args) {
            launch(args);
        }



}
