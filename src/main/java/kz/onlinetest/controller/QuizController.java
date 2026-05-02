package kz.onlinetest.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import kz.onlinetest.model.Question;
import kz.onlinetest.model.TestResult;
import kz.onlinetest.service.TestService;
import kz.onlinetest.ui.SceneNavigator;

public class QuizController {

    @FXML
    private Label progressLabel;
    @FXML
    private Label questionLabel;
    @FXML
    private RadioButton optionA;
    @FXML
    private RadioButton optionB;
    @FXML
    private RadioButton optionC;
    @FXML
    private RadioButton optionD;
    @FXML
    private Button nextButton;

    private final SceneNavigator navigator;
    private final TestService testService;
    private final ToggleGroup answerGroup = new ToggleGroup();

    public QuizController(SceneNavigator navigator, TestService testService) {
        this.navigator = navigator;
        this.testService = testService;
    }

    @FXML
    public void initialize() {
        optionA.setToggleGroup(answerGroup);
        optionB.setToggleGroup(answerGroup);
        optionC.setToggleGroup(answerGroup);
        optionD.setToggleGroup(answerGroup);

        optionA.setUserData(0);
        optionB.setUserData(1);
        optionC.setUserData(2);
        optionD.setUserData(3);
        loadQuestion();
    }

    @FXML
    private void onNextClicked() {
        if (answerGroup.getSelectedToggle() == null) {
            return;
        }

        int selectedOptionId = (int) answerGroup.getSelectedToggle().getUserData();
        testService.submitAnswer(selectedOptionId);

        if (testService.hasNext()) {
            testService.next();
            loadQuestion();
            return;
        }

        TestResult result = testService.finish();
        ResultController resultController = new ResultController(navigator, result);
        navigator.showResult(resultController);
    }

    private void loadQuestion() {
        Question question = testService.getCurrentQuestion();
        progressLabel.setText("Question " + testService.getCurrentQuestionNumber() + " / " + testService.getTotalQuestions());
        questionLabel.setText(question.text());

        optionA.setText(question.options().get(0).text());
        optionB.setText(question.options().get(1).text());
        optionC.setText(question.options().get(2).text());
        optionD.setText(question.options().get(3).text());

        answerGroup.selectToggle(null);
        nextButton.setText(testService.hasNext() ? "Next" : "Finish");
    }
}
