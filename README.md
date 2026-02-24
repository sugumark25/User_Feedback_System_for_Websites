# 📌 Online Feedback Management System

## 📖 Project Overview

The Online Feedback Management System is a backend application developed using **Java, Spring Boot, and MySQL**.  
It enables websites to efficiently collect, store, manage, and filter user feedback through RESTful APIs.  
The system follows a layered architecture to ensure scalability, maintainability, and clean code structure.

---

## 🚀 Features

- ✅ User Management (Create, Read, Update, Delete)
- ✅ Admin Management (CRUD Operations)
- ✅ Website Registration & Management
- ✅ Feedback Submission & Status Update
- ✅ Filter Feedback by:
  - Status
  - Rating
  - Category
  - User
  - Website
- ✅ Email Notification Service
- ✅ OpenAPI 3.1 (Swagger) Documentation
- ✅ Layered Architecture (Controller → Service → Repository)

---

## 🛠️ Tech Stack

- **Backend:** Java 17+
- **Framework:** Spring Boot
- **ORM:** Spring Data JPA (Hibernate)
- **Database:** MySQL
- **Build Tool:** Maven
- **API Documentation:** OpenAPI 3.1 (Swagger)
- **Server Port:** 8081

---
---

# 📂 API Endpoints

---

## 👤 User Controller


GET /users
GET /users/{id}
POST /users
PUT /users/{id}
DELETE /users/{id}


---

## 📝 Feedback Controller


POST /api/feedback
GET /api/feedback/{id}
DELETE /api/feedback/{id}
PUT /api/feedback/{id}/status
GET /api/feedback/website/{websiteId}
GET /api/feedback/user/{userId}
GET /api/feedback/status/{status}
GET /api/feedback/rating/{minRating}
GET /api/feedback/category/{category}
GET /api/feedback/allFeedback


---

## 👨‍💼 Admin Controller


GET /admins
GET /admins/{id}
POST /admins
PUT /admins/{id}
DELETE /admins/{id}


---

## 🌐 Website Controller


GET /api/websites
POST /api/websites
GET /api/websites/user/{userId}
GET /api/websites/search
GET /api/websites/name/{name}
GET /api/websites/exists
GET /api/websites/domain


---

## 📧 Email Controller


POST /email/send


---

# 📖 API Documentation

### Swagger UI

http://localhost:8081/swagger-ui.html


### OpenAPI JSON

http://localhost:8081/v3/api-docs


---

# ⚙️ Installation & Setup Guide

## 1️⃣ Clone the Repository


git clone <your-repository-url>
cd <project-folder>


---

## 2️⃣ Configure MySQL Database

Create a database in MySQL:


CREATE DATABASE feedback_db;


Update `application.properties`:


spring.datasource.url=jdbc:mysql://localhost:3306/feedback_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
server.port=8081


---

## 3️⃣ Build the Project


mvn clean install


---

## 4️⃣ Run the Application


mvn spring-boot:run


Application will start at:


http://localhost:8081


---

# 🏗️ Project Architecture


com.example.feedback
│
├── controller
├── service
├── repository
├── entity
├── dto
└── exception


### Architecture Flow:
Controller → Service → Repository → Database

---

# 🔐 Validation & Error Handling

- Input validation using Spring Validation
- Global Exception Handling
- Proper HTTP Status Codes
- Structured JSON Responses

---

# 📊 Future Enhancements

- 🔐 JWT Authentication
- 👥 Role-Based Authorization
- 📄 Pagination & Sorting
- 📈 Admin Dashboard Analytics
- 🌍 React Frontend Integration
- 🐳 Docker Deployment

---

# 👨‍💻 Author

Sugumar K  
Java Backend Developer  
Specialized in Spring Boot & REST API Development

---

## 🌐 Base URL
