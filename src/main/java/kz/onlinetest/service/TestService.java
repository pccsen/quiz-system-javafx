package kz.onlinetest.service;

import kz.onlinetest.database.QuestionRepository;
import kz.onlinetest.database.ResultRepository;
import kz.onlinetest.model.Question;
import kz.onlinetest.model.TestResult;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public class TestService {

    private final QuestionRepository questionRepository;
    private final ResultRepository resultRepository;
    private List<Question> questions = Collections.emptyList();
    private int currentIndex;
    private int correctAnswers;

    public TestService(QuestionRepository questionRepository, ResultRepository resultRepository) {
        this.questionRepository = questionRepository;
        this.resultRepository = resultRepository;
    }

    public void start() {
        questions = questionRepository.findAll();
        if (questions.isEmpty()) {
            throw new IllegalStateException("No questions available");
        }
        currentIndex = 0;
        correctAnswers = 0;
    }

    public Question getCurrentQuestion() {
        return questions.get(currentIndex);
    }

    public int getCurrentQuestionNumber() {
        return currentIndex + 1;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public void submitAnswer(int selectedOptionId) {
        if (getCurrentQuestion().correctOptionId() == selectedOptionId) {
            correctAnswers++;
        }
    }

    public boolean hasNext() {
        return currentIndex < questions.size() - 1;
    }

    public void next() {
        if (hasNext()) {
            currentIndex++;
        }
    }

    public TestResult finish() {
        double percentage = ((double) correctAnswers / questions.size()) * 100.0;
        TestResult result = new TestResult(
                0,
                questions.size(),
                correctAnswers,
                Math.round(percentage * 100.0) / 100.0,
                LocalDateTime.now()
        );
        resultRepository.save(result);
        return result;
    }
}
