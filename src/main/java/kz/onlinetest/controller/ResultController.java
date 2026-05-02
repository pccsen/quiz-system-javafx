package kz.onlinetest.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import kz.onlinetest.database.QuestionRepository;
import kz.onlinetest.database.ResultRepository;
import kz.onlinetest.model.TestResult;
import kz.onlinetest.service.TestService;
import kz.onlinetest.ui.SceneNavigator;

public class ResultController {

    @FXML
    private Label titleLabel;
    @FXML
    private Label resultDetailsLabel;

    private final SceneNavigator navigator;
    private final TestResult result;

    public ResultController(SceneNavigator navigator, TestResult result) {
        this.navigator = navigator;
        this.result = result;
    }

    @FXML
    public void initialize() {
        titleLabel.setText("Test Completed");
        resultDetailsLabel.setText(
                "Correct answers: %d / %d%nResult: %.2f%%".formatted(
                        result.correctAnswers(),
                        result.totalQuestions(),
                        result.percentage()
                )
        );
    }

    @FXML
    private void onRestartClicked() {
        TestService testService = new TestService(new QuestionRepository(), new ResultRepository());
        testService.start();
        QuizController quizController = new QuizController(navigator, testService);
        navigator.showQuiz(quizController);
    }
}
