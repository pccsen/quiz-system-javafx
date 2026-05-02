package kz.onlinetest;

import javafx.application.Application;
import javafx.stage.Stage;
import kz.onlinetest.controller.StartController;
import kz.onlinetest.database.DatabaseInitializer;
import kz.onlinetest.ui.SceneNavigator;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        DatabaseInitializer initializer = new DatabaseInitializer();
        initializer.initialize();

        SceneNavigator navigator = new SceneNavigator(stage);
        StartController startController = new StartController(navigator);
        navigator.showStart(startController);

        stage.setTitle("Online Test Zhuyesi");
        stage.setMinWidth(960);
        stage.setMinHeight(640);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
