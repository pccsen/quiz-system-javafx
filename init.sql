CREATE DATABASE IF NOT EXISTS online_test_system CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE online_test_system;

CREATE TABLE IF NOT EXISTS questions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    question_text VARCHAR(255) NOT NULL,
    option_a VARCHAR(255) NOT NULL,
    option_b VARCHAR(255) NOT NULL,
    option_c VARCHAR(255) NOT NULL,
    option_d VARCHAR(255) NOT NULL,
    correct_option CHAR(1) NOT NULL
) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS test_results (
    id INT PRIMARY KEY AUTO_INCREMENT,
    total_questions INT NOT NULL,
    correct_answers INT NOT NULL,
    percentage DECIMAL(5,2) NOT NULL,
    completed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

INSERT INTO questions(question_text, option_a, option_b, option_c, option_d, correct_option) VALUES
('Java тілінде OOP-тің негізгі принципі емес?', 'Инкапсуляция', 'Наследование', 'Компиляция', 'Полиморфизм', 'C'),
('JDBC не үшін қолданылады?', 'UI жасау үшін', 'Базаға қосылу үшін', 'Логика жазу үшін', 'Docker баптау үшін', 'B'),
('JavaFX-та интерфейс markup тілі қалай аталады?', 'FXML', 'JAX', 'XMLFX', 'JSP', 'A'),
('Maven файлының негізгі атауы?', 'build.gradle', 'pom.xml', 'mvn.config', 'settings.yaml', 'B'),
('MySQL-де алғашқы кілт қалай белгіленеді?', 'UNIQUE', 'FOREIGN', 'PRIMARY KEY', 'CHECK', 'C'),
('Docker Compose командасы контейнерлерді іске қосады:', 'docker run', 'docker compose up', 'docker build', 'docker start', 'B'),
('Java-да immutable класс мысалы:', 'StringBuilder', 'String', 'ArrayList', 'HashMap', 'B'),
('MVC архитектурасында Controller міндеті:', 'Тек сақтау', 'UI рендер', 'Пайдаланушы әрекетін өңдеу', 'Тек SQL орындау', 'C'),
('SQL-де барлық жазбаны алу сұранысы:', 'GET * FROM table', 'SELECT ALL table', 'SELECT * FROM table', 'FIND table', 'C'),
('Git-та өзгерістерді индексқа қосу:', 'git commit', 'git add .', 'git push', 'git merge', 'B');
