package kz.onlinetest.controller;

import javafx.fxml.FXML;
import kz.onlinetest.database.QuestionRepository;
import kz.onlinetest.database.ResultRepository;
import kz.onlinetest.service.TestService;
import kz.onlinetest.ui.SceneNavigator;

public class StartController {

    private final SceneNavigator navigator;

    public StartController(SceneNavigator navigator) {
        this.navigator = navigator;
    }

    @FXML
    private void onStartClicked() {
        TestService testService = new TestService(new QuestionRepository(), new ResultRepository());
        testService.start();
        QuizController quizController = new QuizController(navigator, testService);
        navigator.showQuiz(quizController);
    }
}
