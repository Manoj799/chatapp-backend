# 🚀 Real-Time Chat Application (Spring Boot)

A scalable real-time chat backend built using Spring Boot, WebSocket, PostgreSQL, and event-driven architecture principles.

---

## 🧠 Features

- User Registration (BCrypt password hashing)
- Real-time messaging using WebSocket (STOMP)
- Conversation-based routing
- Message persistence in PostgreSQL
- Message history API
- Layered clean architecture

---

## 🏗 Architecture

Client → WebSocket → Spring Boot → PostgreSQL → Broadcast to Conversation Topic

---

## 🛠 Tech Stack

- Java 17
- Spring Boot 3
- Spring WebSocket
- Spring Data JPA
- PostgreSQL
- Maven

---

## 🔌 WebSocket Endpoint
/ws


Send messages to:


/app/chat.send


Subscribe to:


/topic/conversation/{conversationId}


---

## 📦 REST APIs

### Register User
POST `/api/users/register`

### Get Messages
GET `/api/messages/{conversationId}`

---

## ▶️ Run Locally

```bash
mvnw spring-boot:run

Database:

PostgreSQL (port 5432)
Database: chatapp
