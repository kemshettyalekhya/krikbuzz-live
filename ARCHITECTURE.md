# Krikbuzz Live – System Architecture

## 1. Architecture Overview

Krikbuzz Live follows a simple full-stack architecture consisting of three main layers:

1. **Frontend Layer:** HTML, CSS, and JavaScript provide the user interface.
2. **Backend Layer:** Java Spring Boot handles application logic and REST APIs.
3. **Database Layer:** PostgreSQL stores application data using Spring Data JPA and Hibernate.

WebSocket communication supports live update notifications between the backend and frontend.

## 2. Architecture Diagram

```mermaid
flowchart TD
    A[User / Web Browser]
    B[HTML, CSS, JavaScript Frontend]
    C[Spring Boot Backend]
    D[REST API Controllers]
    E[Service Layer]
    F[Spring Data JPA / Hibernate]
    G[(PostgreSQL Database)]
    H[Scheduled Ball Simulator]
    I[WebSocket Updates]

    A --> B
    B --> D
    D --> E
    E --> F
    F --> G
    H --> E
    H --> G
    H --> I
    I --> B
```

## 3. Frontend Architecture

The frontend is developed using HTML, CSS, and JavaScript.

The main interface is located at:

`backend/src/main/resources/static/index.html`

Responsibilities:

- Display the live cricket scoreboard.
- Show ball-by-ball records.
- Allow users to submit predictions.
- Display leaderboard information.
- Provide fan chat functionality.
- Provide the Ask the Match interface.
- Communicate with backend APIs.
- Receive WebSocket update notifications.

## 4. Backend Architecture

The backend is developed using Java and Spring Boot.

Main package structure:

| Package | Responsibility |
|---|---|
| config | Application and security configuration |
| controller | REST API endpoints |
| entity | Database entity classes |
| repository | Database access using Spring Data JPA |
| service | Application services and simulator logic |

The backend handles user requests, database operations, match updates, and communication with the frontend.

## 5. Database Design

PostgreSQL is used for persistent data storage.

The main data entities include:

| Entity | Purpose |
|---|---|
| Match | Stores cricket match information and score details |
| Ball | Stores individual ball delivery records |
| User | Stores registered user information |
| Prediction | Stores user match predictions |
| Chat | Stores fan chat messages |

### Entity Relationships

- A match can have multiple ball records.
- Users can submit predictions.
- Users can participate in fan chat.
- Match and ball information is retrieved through backend repositories.

The application uses Spring Data JPA and Hibernate for database operations.

## 6. Real-Time Communication

The application uses a scheduled ball simulator that generates new ball records every three seconds.

The simulator:

1. Generates a delivery with randomly selected runs.
2. Saves the delivery to PostgreSQL.
3. Sends a WebSocket update notification.
4. Allows the frontend to refresh the live match information.

The frontend also periodically requests updated scoreboard information.

## 7. API Architecture

The application uses REST APIs for communication between the frontend and backend.

Main API groups include:

| API Group | Purpose |
|---|---|
| `/api/auth` | User registration and login |
| `/api/matches` | Match information and score |
| `/api/balls` | Ball-by-ball records |
| `/api/predictions` | Match predictions |
| `/api/leaderboard` | Leaderboard information |
| `/api/chat` | Fan chat |
| `/api/ask` | Match question-answer functionality |

WebSocket endpoint:

`/live-updates`

## 8. Technology Choices and Trade-offs

### Java and Spring Boot
Used to develop backend APIs and application logic.

**Trade-off:** Spring Boot provides a structured backend framework, but requires configuration and additional development effort.

### PostgreSQL
Used as the relational database for persistent storage.

**Trade-off:** Provides reliable structured data storage but requires database installation and configuration.

### Spring Data JPA and Hibernate
Used to simplify database operations.

**Trade-off:** Reduces manual SQL development, although complex queries may require additional optimization.

### HTML, CSS, and JavaScript
Used to build a responsive frontend without requiring a separate frontend framework.

**Trade-off:** Simple to develop and integrate, but larger applications may benefit from a component-based framework.

### WebSocket
Used for live update notifications.

**Trade-off:** Supports real-time communication but requires connection management and error handling.

## 9. Current Limitations

- The cricket simulator uses simplified logic and randomly generated runs.
- The current simulator uses match ID `1`.
- Ask the Match uses rule-based responses rather than an external LLM.
- Authentication is a basic demonstration and is not production-ready.
- The current application is a development-stage implementation.

## 10. Future Improvements

- Integrate an external LLM for cricket-related questions and commentary.
- Implement secure authentication and authorization.
- Introduce realistic cricket match simulation.
- Support multiple matches and innings.
- Improve WebSocket connection handling.
- Add application deployment and monitoring.

## 11. Conclusion

Krikbuzz Live demonstrates a full-stack application using Java Spring Boot, PostgreSQL, HTML, CSS, JavaScript, and WebSocket communication.

The architecture separates the frontend, backend, and database responsibilities, making the application easier to understand, maintain, and extend.