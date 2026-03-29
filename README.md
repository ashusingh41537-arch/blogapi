# 📝 Blog API - Spring Boot Backend Project

Blog API is a RESTful backend application built using Spring Boot that allows users to create, manage, and interact with blog posts. This project demonstrates strong backend development concepts such as authentication, API design, and database integration.

---

## 🚀 Features

* 🔐 User Authentication (Login & Register)
* 🧑‍💻 Role-based Authorization (Admin/User)
* ✍️ Create, Update, Delete Blog Posts
* 📂 Category-wise Blog Management
* 💬 Comment System on Posts
* 🔎 Pagination & Sorting Support
* 🔒 Secure APIs using JWT Authentication

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot
* **Security:** Spring Security, JWT
* **Database:** MySQL
* **ORM:** Spring Data JPA (Hibernate)
* **Build Tool:** Maven
* **API Testing:** Postman

---

## 📁 Project Structure

```bash
blogapi/
│── controller/       # REST Controllers
│── service/          # Business Logic
│── repository/       # JPA Repositories
│── entity/           # Database Models
│── config/           # Security Configurations
│── exception/        # Exception Handling
│── BlogApiApplication.java
```

---

## ⚙️ How to Run the Project

### 🔹 1. Clone Repository

```bash
git clone https://github.com/ashusingh41537-arch/blogapi.git
```

### 🔹 2. Configure Database

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blog_db
spring.datasource.username=root
spring.datasource.password=yourpassword
```

---

### 🔹 3. Run Backend

```bash
mvn spring-boot:run
```

👉 Server will start at:

```
http://localhost:8080
```

---

## 📡 API Endpoints (Sample)

| Method | Endpoint           | Description   |
| ------ | ------------------ | ------------- |
| POST   | /api/auth/login    | User Login    |
| POST   | /api/auth/register | User Register |
| GET    | /api/posts         | Get all posts |
| POST   | /api/posts         | Create post   |
| PUT    | /api/posts/{id}    | Update post   |
| DELETE | /api/posts/{id}    | Delete post   |

---

## 🔐 Security

* JWT-based authentication
* Password encryption using BCrypt
* Role-based access control

---

## 🎯 Purpose

This project is built to demonstrate backend development skills using Spring Boot and follows RESTful API design principles. It is suitable for real-world blogging platforms and placement preparation.

---

## 🙋‍♂️ Author

**Akshay Pratap Singh**
BCA Final Year Student | Aspiring Software Engineer

---

⭐ If you like this project, give it a star!
