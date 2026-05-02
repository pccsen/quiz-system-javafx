package kz.onlinetest.database;

import kz.onlinetest.model.AnswerOption;
import kz.onlinetest.model.Question;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class QuestionRepository {

    public List<Question> findAll() {
        String sql = "SELECT id, question_text, option_a, option_b, option_c, option_d, correct_option FROM questions ORDER BY id";
        List<Question> questions = new ArrayList<>();

        try (Connection connection = DatabaseConfig.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                List<AnswerOption> options = List.of(
                        new AnswerOption(0, resultSet.getString("option_a")),
                        new AnswerOption(1, resultSet.getString("option_b")),
                        new AnswerOption(2, resultSet.getString("option_c")),
                        new AnswerOption(3, resultSet.getString("option_d"))
                );
                int correctOptionId = switch (resultSet.getString("correct_option")) {
                    case "A" -> 0;
                    case "B" -> 1;
                    case "C" -> 2;
                    case "D" -> 3;
                    default -> throw new IllegalStateException("Invalid option value in DB");
                };
                questions.add(new Question(id, resultSet.getString("question_text"), options, correctOptionId));
            }
            return questions;
        } catch (SQLException exception) {
            throw new IllegalStateException("Failed to load questions", exception);
        }
    }
}
