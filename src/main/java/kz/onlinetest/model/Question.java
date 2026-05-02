package kz.onlinetest.model;

import java.util.List;

public record Question(int id, String text, List<AnswerOption> options, int correctOptionId) {
}
