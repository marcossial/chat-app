# Spring WebSocket Chat Application

A simple real-time chat application built with Java 21 and Spring Boot, developed to explore WebSocket communication.

The application enables real-time message exchange between connected clients.

## Tech Stack

|---|---|
| Java 21 |
| Spring Boot 4.2.1 |
| Spring WebSocket |
| STOMP |
|---|---|

## Project Structure

```text
src/
└── main/
    ├── java/dev/marcossial/chatApp/
    │   ├── config/       # WebSocket configuration
    │   ├── controller/   # Message handling endpoints
    │   └── domain/       # Message data structures
    │
    └── resources/
        └── static/       # Static web client
```

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven

### Installation

1. Clone the repository:

```bash
git clone https://github.com/marcossial/chat-app.git
```

2. Navigate to the project directory:

```bash
cd chat-app
```

3. Run the application:

```bash
mvn spring-boot:run
```

4. Open your browser and access:

```text
http://localhost:8080
```

## Learning Objectives

This project was developed to explore:

- WebSocket connections and bidirectional communication.
- STOMP messaging protocol.
- Spring WebSocket configuration.
- Message handling and broadcasting.