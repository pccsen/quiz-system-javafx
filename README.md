# Online Test Zhuyesi

Production-style desktop application for online testing built with Java 26, JavaFX, Maven, MySQL, JDBC, Docker and Git.

## Features

- Start test from a dedicated start screen
- Render questions one-by-one with 4 answer options
- Validate selected answer and move with `Next` button
- Calculate final score and percentage instantly
- Show final result on completion screen
- Persist each completed attempt to MySQL (`test_results` table)

## Tech Stack

- Java 26
- JavaFX
- Maven
- MySQL 8
- JDBC (MySQL Connector/J)
- Docker + Docker Compose
- Git

## Project Structure

```text
online-test-system/
├── src/
│   └── main/
│       ├── java/kz/onlinetest/
│       │   ├── MainApp.java
│       │   ├── controller/
│       │   ├── database/
│       │   ├── model/
│       │   ├── service/
│       │   └── ui/
│       └── resources/
│           ├── css/style.css
│           └── ui/*.fxml
├── Dockerfile
├── docker-compose.yml
├── init.sql
├── pom.xml
├── README.md
└── .gitignore
```

## Run Instructions

### 1) Start MySQL in Docker

```bash
docker compose up -d
```

### 2) Build project

```bash
mvn clean package
```

### 3) Run JavaFX application

```bash
mvn javafx:run
```

## Environment Variables (optional)

Default DB settings are already configured:

- `DB_URL=jdbc:mysql://localhost:3306/online_test_system?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`
- `DB_USER=test_user`
- `DB_PASSWORD=test_password`

To override:

```bash
export DB_URL="jdbc:mysql://localhost:3306/online_test_system?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
export DB_USER="test_user"
export DB_PASSWORD="test_password"
```

## Docker Commands

```bash
# Start DB
docker compose up -d

# View logs
docker compose logs -f mysql

# Stop services
docker compose down

# Stop and remove DB volume
docker compose down -v
```

## SQL Initialization

`init.sql` creates:

- `questions` table
- `test_results` table
- 10 seed questions for quiz flow

## Git

```bash
git init
git add .
git commit -m "Initial commit"
```