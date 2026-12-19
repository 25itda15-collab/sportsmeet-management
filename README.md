# 🏆 Sports Meet Login System

## 📌 Project Description

The Sports Meet Login System is a web-based application developed using Java Servlets, JDBC, HTML and MySQL. It allows users to register, log in and view registered user details.

This project demonstrates Java web application development using the MVC architecture and database connectivity.

## 🚀 Technologies Used

- Java
- Java Servlets
- JDBC
- MySQL Database
- HTML
- Apache Tomcat 9
- Eclipse IDE
- MySQL Workbench

## ✨ Features

- User Registration (Sign Up)
- User Login Authentication
- Database Connectivity using JDBC
- PreparedStatement for SQL queries
- Session Management
- Display Registered Users
- Logout Functionality
- Server Date and Time Display
- Student Register Number in Footer

## 📂 Project Structure

```text
SportsMeetLogin/
│
├── src/main/java/
│   └── in/kit/wad/
│       ├── model/
│       │   └── User.java
│       ├── dao/
│       │   └── UserDAO.java
│       ├── servlet/
│       │   ├── SignupServlet.java
│       │   ├── LoginServlet.java
│       │   └── WelcomeServlet.java
│       └── util/
│           └── DBUtil.java
│
└── src/main/webapp/
    ├── signup.html
    └── login.html
```

## ⚙️ How to Run the Project

1. Open Eclipse IDE.
2. Import the SportsMeetLogin project.
3. Configure Apache Tomcat 9.
4. Start MySQL Server.
5. Create the required database and user table.
6. Configure database connection details in DBUtil.java.
7. Run the project on the Tomcat server.
8. Open the signup page in your browser.
9. Register a new user and log in.
10. View the registered users on the Welcome page.

## 🗄️ Database

Database Name: `sports_meet`

Table Name: `sports_users`

The database stores user registration information such as username, password, email and user ID.

## 🎯 Learning Outcomes

- Understanding Java Servlet programming.
- Implementing JDBC database connectivity.
- Using MVC architecture.
- Managing user sessions.
- Performing database operations using PreparedStatement.
- Developing a dynamic web application.

## 👩‍💻 Developed By

Jaisri

**Project:** Sports Meet Login System

---

⭐ Thank you for visiting my project!
