package kz.onlinetest.ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import kz.onlinetest.controller.QuizController;
import kz.onlinetest.controller.ResultController;
import kz.onlinetest.controller.StartController;

import java.io.IOException;

public class SceneNavigator {

    private static final String CSS_PATH = "/css/style.css";
    private final Stage stage;

    public SceneNavigator(Stage stage) {
        this.stage = stage;
    }

    public void showStart(StartController controller) {
        showView("/ui/start-view.fxml", controller);
    }

    public void showQuiz(QuizController controller) {
        showView("/ui/quiz-view.fxml", controller);
    }

    public void showResult(ResultController controller) {
        showView("/ui/result-view.fxml", controller);
    }

    private void showView(String fxmlPath, Object controller) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            loader.setController(controller);
            Parent root = loader.load();
            double width = stage.getWidth() > 0 ? stage.getWidth() : stage.getMinWidth();
            double height = stage.getHeight() > 0 ? stage.getHeight() : stage.getMinHeight();
            Scene scene = new Scene(root, width, height);
            scene.getStylesheets().add(getClass().getResource(CSS_PATH).toExternalForm());
            stage.setScene(scene);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load FXML: " + fxmlPath, exception);
        }
    }
}
