package kz.onlinetest.model;

import java.time.LocalDateTime;

public record TestResult(int id, int totalQuestions, int correctAnswers, double percentage, LocalDateTime completedAt) {
}
