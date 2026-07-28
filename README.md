# Your Car Your Way — Live Chat PoC
![Angular](https://img.shields.io/badge/Angular_16-red?logo=angular&logoColor=white)
![PrimeNG](https://img.shields.io/badge/PrimeNG_16-3B82F6?logo=prime&logoColor=white)
![Java](https://img.shields.io/badge/Java_17-007396?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_3.3-6DB33F?logo=springboot&logoColor=white)
![WebSocket](https://img.shields.io/badge/WebSocket-STOMP-black?logo=websocket&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL_8-4479A1?logo=mysql&logoColor=white)

**Your Car Your Way** is a car rental company replacing its national web applications with a single, centralized platform. Before committing to full-scale development, this repository provides a **Proof of Concept (PoC)** demonstrating the technical feasibility of one specific feature from the Business Requirements: **live chat with a customer service advisor**.

The PoC is intentionally scoped to this single feature only — no authentication, no video conferencing, no asynchronous messaging, no booking flow. Its sole purpose is to validate the real-time chat mechanism (WebSocket/STOMP) and message persistence (MySQL) described in the Architecture Definition Document, ahead of a demo to the business stakeholder.

<br>

## Technical Highlights

| Area | Description |
|------|--------------|
| **Frontend** | Angular 16 + PrimeNG (SCSS) |
| **Backend** | Spring Boot 3.3.5, Java 17 |
| **Real-time** | WebSocket with STOMP protocol (`@stomp/stompjs` + `sockjs-client`) |
| **Persistence** | Spring Data JPA + MySQL 8 |
| **Architecture** | REST controller (conversation creation, history) + STOMP controller (live messaging) |
| **Identification** | No authentication in scope — a simple pseudo + role (Client / Advisor) picker simulates both sides of the conversation |

<br>

## Installation

### 1. Clone the repository
```bash
git clone https://github.com/LineLsr/open-classrooms-ycyw.git
cd open-classrooms-ycyw
```

### 2. Database setup (MySQL)
Create an empty database:
```sql
CREATE DATABASE ycyw_chat_poc CHARACTER SET utf8mb4;
```
Credentials are read from `backend/src/main/resources/application.properties` (defaults to `root` / env-overridable via `DB_USERNAME` / `DB_PASSWORD`). Tables are created automatically on startup (`ddl-auto=update`) — no manual migration needed.

### 3. Run the backend
```bash
cd backend
mvn spring-boot:run
```
The API and WebSocket endpoint will be available at `http://localhost:8080`.

### 4. Run the frontend
```bash
cd frontend
npm install
npm start
```
Visit `http://localhost:4200` in your browser.

<br>

## Trying out the chat

The chat requires two browser tabs to simulate both sides of the conversation:

1. **Tab 1** — pick a pseudo, select role **Client**, and join. A new conversation is created and its id is shown on screen.
2. **Tab 2** — pick a pseudo, select role **Advisor**, and enter the conversation id from Tab 1 to join it.
3. Exchange messages between the two tabs — they arrive in real time via WebSocket.
4. Refresh either tab: the message history reloads from MySQL, confirming persistence.

<br>

## Project structure

### Backend (`backend/src/main/java/com/ycyw/backend`)
- `config` : WebSocket/STOMP broker configuration, CORS
- `model` : JPA entities (`ConversationSupport`, `MessageSupport`) and enums
- `repository` : Spring Data JPA repositories
- `service` : `ChatService` — conversation creation, message persistence and history
- `controller` : `ChatController` (STOMP messaging) and `ConversationRestController` (REST)
- `dto` : request/response payloads

### Frontend (`frontend/src/app`)
- `chat/chat.service.ts` : STOMP client wrapper + REST calls
- `chat/chat-join` : pseudo + role selection screen
- `chat/chat-room` : chat window (message history, real-time exchange)

<br>

## Notes
This project is a **fictional educational project** developed as part of an **OpenClassrooms certification program**. It was created for learning purposes only and does not represent a real-world application or organization. The PoC deliberately covers only the live chat feature — account management, video conferencing, asynchronous messaging, and the car rental booking flow are covered by the Business Requirements and Architecture Definition Document but out of scope here.
