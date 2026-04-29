# 📱 Mobile Banking App (Fullstack)

A fullstack mobile banking application built with:

- **Frontend**: React Native (Expo)
- **Backend**: Spring Boot (Java)
- **Database**: H2 (In-Memory)
- **Authentication**: JWT (JSON Web Token)

---

# 🚀 Features

- 🔐 User Authentication (Login with JWT)
- 🏦 View Account Balance
- 💳 Basic Transaction Handling (optional extension)
- 📡 REST API Integration
- ⚡ Lightweight in-memory database (H2)

---

# 🏗️ Architecture


# ⚙️ Backend Setup (Spring Boot)

## ✅ Requirements
- Java 17+
- Maven

## ▶️ Run Backend

```bash
mvn spring-boot:run
🔧 Configuration (application.properties)
server.port=8080

spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=create
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

jwt.secret=secretkey
🧪 H2 Console

Access:

http://localhost:8080/h2-console

Use:

JDBC URL: jdbc:h2:mem:testdb
User: sa
Password: (empty)
🔐 Authentication Flow
User login via /auth/login
Backend validates credentials
JWT token generated
Token stored in frontend (AsyncStorage)
Token sent in headers:
Authorization: Bearer <token>
📡 API Endpoints
🔑 Auth
POST /auth/login

Request:

{
  "username": "imam",
  "password": "123"
}

Response:

{
  "token": "jwt-token"
}
🏦 Account
GET /api/balance/{username}

Header:

Authorization: Bearer <token>
📱 Frontend Setup (React Native)
✅ Requirements
Node.js (LTS)
npm / npx
Expo CLI
▶️ Run Frontend
npx create-expo-app mobile-banking
cd mobile-banking
npm install
npm start
🔧 API Configuration

Update base URL:

baseURL: "http://10.0.2.2:8080" // Android emulator

Or for real device:

baseURL: "http://YOUR_IP:8080"
💾 JWT Storage

Stored using:

AsyncStorage
🔄 Data Flow
React Native → Axios → Spring Boot → JPA → H2 DB
🧠 Tech Stack
Backend
Java 17
Spring Boot
Spring Security
JWT
JPA (Hibernate)
H2 Database
Frontend
React Native (Expo)
Axios
React Navigation
AsyncStorage
⚠️ Notes
H2 database is in-memory (data resets on restart)
JWT secret should be secured in production
Password should be hashed (e.g., BCrypt)
🚀 Future Improvements
✅ Register endpoint
🔁 Transfer feature
📊 Transaction history
🔐 Refresh token mechanism
🐳 Docker support
☁️ Deploy to cloud
👨‍💻 Author

Imam Ramadani
Fullstack Developer (Java Spring Boot & React Native)


---

# 🎯 Tips (Important for Interview)

When you show this project, say:

- “This is a fullstack mobile banking app with JWT authentication”
- “Frontend communicates via REST API using Axios”
- “Backend uses layered architecture (Controller → Service → Repository)”
- “H2 is used for lightweight testing”

---

If you want next upgrade:
- add Swagger docs
- add refresh token
- make UI more “banking-like”
- dockerize full project

Just tell me 👍