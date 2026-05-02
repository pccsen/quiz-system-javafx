package kz.onlinetest.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class DatabaseInitializer {

    public void initialize() {
        try (Connection connection = DatabaseConfig.getConnection()) {
            createSchema(connection);
            seedQuestions(connection);
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to initialize database", exception);
        }
    }

    private void createSchema(Connection connection) throws SQLException {
        String alterDatabase = "ALTER DATABASE online_test_system CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
        String createQuestions = """
                CREATE TABLE IF NOT EXISTS questions (
                    id INT PRIMARY KEY AUTO_INCREMENT,
                    question_text VARCHAR(255) NOT NULL,
                    option_a VARCHAR(255) NOT NULL,
                    option_b VARCHAR(255) NOT NULL,
                    option_c VARCHAR(255) NOT NULL,
                    option_d VARCHAR(255) NOT NULL,
                    correct_option CHAR(1) NOT NULL
                ) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci
                """;
        String createResults = """
                CREATE TABLE IF NOT EXISTS test_results (
                    id INT PRIMARY KEY AUTO_INCREMENT,
                    total_questions INT NOT NULL,
                    correct_answers INT NOT NULL,
                    percentage DECIMAL(5,2) NOT NULL,
                    completed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                ) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci
                """;

        try (Statement statement = connection.createStatement()) {
            statement.execute(alterDatabase);
            statement.execute(createQuestions);
            statement.execute(createResults);
        }
    }

    private void seedQuestions(Connection connection) throws SQLException {
        String countSql = "SELECT COUNT(*) FROM questions";
        int totalQuestions;
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(countSql)) {
            resultSet.next();
            totalQuestions = resultSet.getInt(1);
        }

        if (totalQuestions > 0 && hasBrokenEncoding(connection)) {
            try (Statement statement = connection.createStatement()) {
                statement.executeUpdate("TRUNCATE TABLE questions");
            }
            totalQuestions = 0;
        }

        if (totalQuestions > 0) {
            return;
        }

        String insertSql = """
                INSERT INTO questions(question_text, option_a, option_b, option_c, option_d, correct_option)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        List<String[]> rows = List.of(
                new String[]{"Java тілінде OOP-тің негізгі принципі емес?", "Инкапсуляция", "Наследование", "Компиляция", "Полиморфизм", "C"},
                new String[]{"JDBC не үшін қолданылады?", "UI жасау үшін", "Базаға қосылу үшін", "Логика жазу үшін", "Docker баптау үшін", "B"},
                new String[]{"JavaFX-та интерфейс markup тілі қалай аталады?", "FXML", "JAX", "XMLFX", "JSP", "A"},
                new String[]{"Maven файлының негізгі атауы?", "build.gradle", "pom.xml", "mvn.config", "settings.yaml", "B"},
                new String[]{"MySQL-де алғашқы кілт қалай белгіленеді?", "UNIQUE", "FOREIGN", "PRIMARY KEY", "CHECK", "C"},
                new String[]{"Docker Compose командасы контейнерлерді іске қосады:", "docker run", "docker compose up", "docker build", "docker start", "B"},
                new String[]{"Java-да immutable класс мысалы:", "StringBuilder", "String", "ArrayList", "HashMap", "B"},
                new String[]{"MVC архитектурасында Controller міндеті:", "Тек сақтау", "UI рендер", "Пайдаланушы әрекетін өңдеу", "Тек SQL орындау", "C"},
                new String[]{"SQL-де барлық жазбаны алу сұранысы:", "GET * FROM table", "SELECT ALL table", "SELECT * FROM table", "FIND table", "C"},
                new String[]{"Git-та өзгерістерді индексқа қосу:", "git commit", "git add .", "git push", "git merge", "B"}
        );

        try (PreparedStatement preparedStatement = connection.prepareStatement(insertSql)) {
            for (String[] row : rows) {
                preparedStatement.setString(1, row[0]);
                preparedStatement.setString(2, row[1]);
                preparedStatement.setString(3, row[2]);
                preparedStatement.setString(4, row[3]);
                preparedStatement.setString(5, row[4]);
                preparedStatement.setString(6, row[5]);
                preparedStatement.addBatch();
            }
            preparedStatement.executeBatch();
        }
    }

    private boolean hasBrokenEncoding(Connection connection) throws SQLException {
        String sql = "SELECT question_text FROM questions ORDER BY id LIMIT 1";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            if (!resultSet.next()) {
                return false;
            }
            String value = resultSet.getString(1);
            return value != null && (value.contains("Ð") || value.contains("Ñ"));
        }
    }
}
