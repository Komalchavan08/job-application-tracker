# 📋 Job Application Tracker

A full-stack web application built with **Java Spring Boot** to help job seekers track and manage their job applications efficiently — all in one place.

---

## 🖥️ Screenshots


| Dashboard | Add Job Form |
|-----------|--------------|
| ![Dashboard](screenshots/dashboard.png) | ![Add Job](screenshots/add-job.png) |

---

## ✨ Features

- 📊 **Dashboard** — View total applications with status-wise counts (Applied, Interview, Offer, Rejected)
- ➕ **Add Job** — Add new job applications with company, role, location, status, date and notes
- ✏️ **Edit Job** — Update any existing job application
- 🗑️ **Delete Job** — Remove applications you no longer need
- 📅 **Sorted by Date** — Jobs displayed with most recent applications first
- ✅ **Flash Messages** — Success notifications after every add, edit or delete action

---

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java 17 | Core programming language |
| Spring Boot 3.5 | Backend framework |
| Spring MVC | Handling HTTP requests |
| Spring Data JPA | Database operations |
| Hibernate | ORM — Object Relational Mapping |
| MySQL | Relational database |
| Thymeleaf | Server-side template engine |
| HTML & CSS | Frontend UI |
| Maven | Build tool |
| Apache Tomcat | Embedded web server |

---

## 📁 Project Structure

```
jobtracker/
│
├── src/
│   ├── main/
│   │   ├── java/com/komal/jobtracker/
│   │   │   ├── model/
│   │   │   │   └── Job.java               # Entity class mapped to DB table
│   │   │   ├── repository/
│   │   │   │   └── JobRepository.java     # JPA Repository interface
│   │   │   ├── service/
│   │   │   │   └── JobService.java        # Business logic layer
│   │   │   ├── HomeController.java        # Handles all HTTP requests
│   │   │   └── JobtrackerApplication.java # Main entry point
│   │   │
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── index.html             # Dashboard page
│   │       │   └── add-job.html           # Add/Edit job form
│   │       ├── static/
│   │       │   └── Images/
│   │       │       └── logo.png
│   │       └── application.properties     # App configuration
│   │
│   └── test/
│       └── JobtrackerApplicationTests.java
│
├── pom.xml                                # Maven dependencies
└── README.md
```

---

## ▶️ Run the Application

1. Open the project in IntelliJ
2. Run `JobtrackerApplication.java`

## 🌐 Open in Browser

```
http://localhost:8081
```

---

## 🏗️ Architecture

This project follows a standard **3-Layer Architecture**:

```
Browser Request
      ↓
HomeController  (Spring MVC — handles HTTP requests)
      ↓
JobService      (Business Logic Layer)
      ↓
JobRepository   (Spring Data JPA — database operations)
      ↓
MySQL Database
```

---

## 👩‍💻 Author

**Komal**
- MCA Student
- GitHub: [@Komalchavan08](https://github.com/Komalchavan08)

---

## 📌 Note

> This project was built as a personal tool to track job applications during my own job search as a fresher — making it practically useful beyond just a college project.