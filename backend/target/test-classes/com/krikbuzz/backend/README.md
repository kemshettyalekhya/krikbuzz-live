# Krikbuzz Live – Live Cricket Match Centre

## 1. Project Overview

Krikbuzz Live is a full-stack, mobile-friendly cricket match centre developed to provide an interactive cricket experience.

The application provides live match score updates, ball-by-ball records, match predictions, a leaderboard, fan chat, and a cricket question-answer feature.

It is developed using Java Spring Boot, PostgreSQL, HTML, CSS, and JavaScript.

## 2. Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | REST API development |
| PostgreSQL | Database |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| HTML | Frontend structure |
| CSS | Frontend styling |
| JavaScript | Frontend functionality |
| WebSocket | Live update communication |
| Maven | Build and dependency management |

## 3. Features and Implementation Status

| Feature | Status |
|---|---|
| Live cricket scoreboard | Implemented |
| Automatic ball simulation | Implemented |
| Ball-by-ball feed | Implemented |
| Match predictions | Implemented |
| Leaderboard | Implemented |
| Fan chat | Implemented |
| Ask the Match | Implemented (rule-based) |
| User registration | Basic implementation |
| User login | Basic demonstration |
| PostgreSQL persistence | Implemented |
| WebSocket communication | Implemented |
| Responsive dashboard | Implemented |
| External LLM integration | Not implemented |
| Production-ready authentication | Not implemented |

## 4. Project Structure

```text
krikbuzz/
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/krikbuzz/
│   │   │   │   ├── config/
│   │   │   │   ├── controller/
│   │   │   │   ├── entity/
│   │   │   │   ├── repository/
│   │   │   │   └── service/
│   │   │   │
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── static/
│   │   │           └── index.html
│   │   │
│   │   └── test/
│   │
│   ├── pom.xml
│   └── mvnw.cmd
│
├── screenshots/
│   ├── 01-live-score.png
│   ├── 02-ball-by-ball.png
│   ├── 03-predictions.png
│   ├── 04-leaderboard.png
│   ├── 05-fan-chat.png
│   └── 06-ask-the-match.png
│
├── .env.example
├── ARCHITECTURE.md
└── README.md
```

## 5. Prerequisites

- Java Development Kit (JDK) 21
- PostgreSQL
- Visual Studio Code
- Modern web browser

## 6. Environment Configuration

Configure the following environment variables for the database connection:

```env
DB_URL=jdbc:postgresql://localhost:5432/krikbuzz
DB_USERNAME=postgres
DB_PASSWORD=your_postgres_password
```

Create a local `.env` file or configure the corresponding environment variables in your system.

**Important:** Never commit actual database passwords, API keys, or other secrets to GitHub.

The `.env.example` file contains placeholder values only.

## 7. How to Run the Project Locally

### Step 1: Start PostgreSQL

Make sure the PostgreSQL service is running.

### Step 2: Create the Database

```sql
CREATE DATABASE krikbuzz;
```

### Step 3: Configure Database Credentials

Update `backend/src/main/resources/application.properties` with your local PostgreSQL credentials.

Ensure actual credentials are kept out of the public repository.

### Step 4: Open the Backend

Open the `backend` folder in Visual Studio Code.

### Step 5: Open Terminal

Select Terminal → New Terminal.

Make sure the terminal is inside the backend directory.

### Step 6: Set JAVA_HOME (if required)

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot"
```

### Step 7: Start the Application

```powershell
.\mvnw.cmd spring-boot:run
```

Wait for Spring Boot to start successfully.

### Step 8: Open the Application

Visit:

```text
http://localhost:8081
```

The Krikbuzz Live dashboard will open.

Keep the backend terminal running while using the application.

## 8. Database

PostgreSQL is used for persistent application data.

The database stores:

- Match information
- Ball-by-ball records
- User information
- Match predictions
- Fan chat messages

Spring Data JPA and Hibernate handle database operations.

## 9. Real-Time Communication

The application uses WebSocket communication to send live update notifications from the backend to the frontend.

A scheduled ball simulator generates new ball records at regular three-second intervals and stores them in PostgreSQL.

The frontend periodically refreshes the scoreboard to display updated match information.

## 10. Test Login Information

The application provides basic registration and login functionality.

Users can register a demo account through the application.

**Demo credentials:** Use an account registered locally during testing. No real user credentials or passwords are published in this repository.

Authentication is currently a basic demonstration and is not suitable for production use.

## 11. AI Usage Disclosure

AI tools were used as development assistance during the project.

AI assistance included:
- Understanding Spring Boot concepts and project structure.
- Debugging Java and database configuration issues.
- Improving frontend implementation.
- Reviewing and organizing project documentation.
- Understanding API and WebSocket integration.

The application currently uses rule-based responses for the Ask the Match feature. External LLM integration has not been implemented.

The developer reviewed, tested, and worked through the implementation and should be able to explain the submitted code.

## 12. Implementation Notes and Limitations

- The current ball simulator uses simplified cricket logic and randomly generates runs.
- The simulator currently uses match ID `1`.
- Ask the Match uses rule-based responses.
- External AI/LLM integration is not implemented.
- Authentication is a basic demonstration and is not production-ready.
- The simulator does not yet implement all real-world cricket rules.

## 13. Future Enhancements

- Integrate an AI-powered cricket assistant.
- Implement secure authentication and authorization.
- Improve the cricket simulator with realistic cricket rules.
- Support multiple matches and innings.
- Improve prediction accuracy calculations.
- Enhance leaderboard and fan engagement features.
- Deploy the application to a cloud platform.

## 14. Screenshots

The `screenshots` folder contains images demonstrating:

1. Live Score Dashboard
2. Ball-by-Ball Updates
3. Match Predictions
4. Leaderboard
5. Fan Chat
6. Ask the Match

## 15. Author

Developed as a Full Stack Development Project.