# 📋 TaskFlow

A Java-based **Task Management System** built using **Maven**, **MySQL**, and the **MVC Architecture**. TaskFlow enables users to organize their work efficiently by creating, updating, categorizing, and tracking tasks through a console-based interface while demonstrating the use of multiple software design patterns.

---

## 🚀 Features

- 👤 User Registration & Login
- ✅ Create, Update and Delete Tasks
- 📂 Category Management
- 🔍 Search Tasks by Status
- 📊 Dashboard with Task Statistics
- 📈 Sort Tasks by
  - Priority
  - Due Date
  - Estimated Time
- 🔔 Notification System using Observer Pattern
- 🏭 Task Creation using Factory Pattern
- 🎯 Sorting using Strategy Pattern
- ⚡ Command Execution using Command Pattern
- 💾 MySQL Database Integration

---

## 🛠️ Tech Stack

| Technology | Used |
|------------|------|
| Java | Core Application |
| Maven | Dependency Management |
| MySQL | Database |
| JDBC | Database Connectivity |
| MVC Architecture | Project Structure |
| Git & GitHub | Version Control |

---

## 📂 Project Structure

```
TaskFlow
│
├── src
│   ├── main
│   │   ├── java
│   │   └── resources
│
├── pom.xml
├── README.md
└── .gitignore
```

---

## 🏗️ Design Patterns Implemented

### 🏭 Factory Pattern
Used to create Task objects with default values and reduce object creation complexity.

### 🔔 Observer Pattern
Automatically notifies users whenever a task is created, updated, or deleted.

### 🎯 Strategy Pattern
Allows dynamic sorting of tasks by different criteria without modifying existing code.

### ⚡ Command Pattern
Encapsulates Create, Update and Delete operations into separate command classes.

---

## 📊 Functional Modules

- Authentication
- Task Management
- Category Management
- Dashboard
- Search
- Sorting
- Notifications

---

## ⚙️ Database

The project uses **MySQL** for persistent data storage.

Example database configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskflow
spring.datasource.username=root
spring.datasource.password=your_password
```

Update the database credentials in the configuration before running the project.

---

## ▶️ How to Run

1. Clone the repository

```bash
git clone https://github.com/thecoderSky/TaskFlow.git
```

2. Open the project in IntelliJ IDEA or Eclipse.

3. Create the MySQL database.

4. Update the database credentials.

5. Run the application.

---

## 📸 Screenshots

Screenshots will be added soon.

---

## 🔮 Future Enhancements

- GUI Version
- Email Notifications
- File Export (CSV/PDF)
- REST API
- Role-Based Authentication
- Cloud Deployment

---

## 👨‍💻 Author

**Umang Gupta**

GitHub: https://github.com/thecoderSky

---

## ⭐ If you found this project useful, consider giving it a star!
