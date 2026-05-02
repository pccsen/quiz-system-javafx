package kz.onlinetest.database;

import kz.onlinetest.model.TestResult;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ResultRepository {

    public void save(TestResult result) {
        String sql = """
                INSERT INTO test_results(total_questions, correct_answers, percentage, completed_at)
                VALUES (?, ?, ?, ?)
                """;
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, result.totalQuestions());
            preparedStatement.setInt(2, result.correctAnswers());
            preparedStatement.setBigDecimal(3, BigDecimal.valueOf(result.percentage()));
            preparedStatement.setObject(4, result.completedAt());
            preparedStatement.executeUpdate();
        } catch (SQLException exception) {
            throw new IllegalStateException("Failed to save test result", exception);
        }
    }
}
