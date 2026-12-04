# 🚀 Online Project Management Tool

\<p align="center">
&#x20; \<strong>A Java Swing-Based Desktop Application for Project and Task Management\</strong>
\</p>

\<p align="center">
&#x20; Java • Java Swing • MySQL • JDBC • Maven • Servlets
\</p>

---

## 📌 About the Project

**Online Project Management Tool** is a Java-based desktop application developed to simplify project and task management.

The application provides separate role-based dashboards for Admin, Project Manager, and Team Member. It helps users manage projects, assign tasks, and monitor task progress through a graphical user interface developed using **Java Swing**.

MySQL is used for database storage, and JDBC provides database connectivity.

This project is developed as part of the B.Tech CSE (Artificial Intelligence) academic curriculum at **Galgotias University**.

## ✨ Key Features

- 🔐 User login and authentication
- 👥 Role-based access control
- 🛠️ Admin dashboard
- 📁 Project management
- 📋 Task creation and assignment
- 🔄 Task status management
- 🧑‍💻 Team Member dashboard
- 🗄️ MySQL database connectivity using JDBC
- 🧵 Multithreading support for task updates
- 🧩 Modular Java package structure
- 🌐 Additional Servlet-based HTTP endpoints

## 👤 User Roles

| Role                | Responsibilities                           |
| ------------------- | ------------------------------------------ |
| **Admin**           | User management and project management     |
| **Project Manager** | Manage projects and assign tasks           |
| **Team Member**     | View assigned tasks and update task status |

## 🛠️ Technology Stack

| Technology         | Purpose                                   |
| ------------------ | ----------------------------------------- |
| Java               | Application logic and OOP                 |
| Java Swing         | Desktop graphical user interface          |
| MySQL              | Relational database                       |
| JDBC               | Java–MySQL connectivity                   |
| IntelliJ IDEA      | Development environment                   |
| MySQL Workbench    | Database management                       |
| Maven              | Dependency management and build packaging |
| Jakarta Servlets   | HTTP request handling                     |
| Apache Tomcat 10.1 | Servlet deployment environment            |

## 🏗️ System Architecture

The desktop application follows a modular architecture:

```text
        User
         |
         v
    Java Swing GUI
         |
         v
     Service Layer
         |
         v
  Database Service Layer
         |
         v
        JDBC
         |
         v
    MySQL Database
```

The additional Servlet component provides HTTP endpoints separately from the primary desktop interface.

## 📂 Project Structure

```text
OnlineProjectManagementTool/
│
├── src/
│   └── projectmanagement/
│       ├── gui/
│       │   ├── LoginFrame.java
│       │   └── DashboardFrame.java
│       │
│       ├── model/
│       │   ├── User.java
│       │   ├── Project.java
│       │   └── Task.java
│       │
│       ├── service/
│       │   ├── AuthService.java
│       │   ├── UserService.java
│       │   ├── UserDBService.java
│       │   ├── ProjectService.java
│       │   ├── ProjectDBService.java
│       │   ├── TaskService.java
│       │   ├── TaskDBService.java
│       │   ├── TaskOperations.java
│       │   └── TaskUpdateThread.java
│       │
│       ├── servlet/
│       │   ├── LoginServlet.java
│       │   ├── LogoutServlet.java
│       │   ├── ProjectServlet.java
│       │   └── TaskServlet.java
│       │
│       └── util/
│           ├── DBConnection.java
│           ├── PasswordUtil.java
│           └── Role.java
│
├── pom.xml
└── README.md
```

## 🗄️ Database Design

**Database Name:** `projectmanagement`

The project uses three main database tables:

### 1. Users Table

Stores user information such as:

- User ID
- Name
- Email
- Password
- Role

### 2. Projects Table

Stores project information such as:

- Project ID
- Project Name
- Description
- Status
- Manager ID

### 3. Tasks Table

Stores task information such as:

- Task ID
- Task Name
- Description
- Status
- Project ID
- Assigned User ID

### Database Relationships

- A user can manage projects.
- A project can contain multiple tasks.
- A user can be assigned tasks.

## ⚙️ Getting Started

### Prerequisites

Install the following software:

- Java Development Kit (JDK)
- IntelliJ IDEA
- MySQL Server
- MySQL Workbench
- MySQL Connector/J
- Apache Maven

### Step 1: Clone the Repository

```bash
git clone https://github.com/yashveer-backend/OnlineProjectManagementTool-GU.git
```

### Step 2: Open the Project

1. Open IntelliJ IDEA.
2. Select **Open**.
3. Choose the downloaded project folder.
4. Allow Maven to load the dependencies.

### Step 3: Configure MySQL

1. Start MySQL Server.
2. Create a database named `projectmanagement`.
3. Create the required `users`, `projects`, and `tasks` tables.
4. Configure the connection in `DBConnection.java`.

### Step 4: Configure Database Credentials

Set these environment variables for your local setup:

```text
DB_URL=jdbc:mysql://localhost:3306/projectmanagement
DB_USER=your_mysql_username
DB_PASSWORD=your_mysql_password
```

Use your own database credentials. Never upload passwords or other secrets to GitHub.

### Step 5: Run the Desktop Application

Open the main application entry point in IntelliJ IDEA and run it.

## 🌐 Additional Servlet Endpoints

The project contains the following Servlet classes:

| Servlet        | Endpoint        | HTTP Method |
| -------------- | --------------- | ----------- |
| LoginServlet   | `/api/login`    | POST        |
| LogoutServlet  | `/api/logout`   | POST        |
| ProjectServlet | `/api/projects` | GET         |
| TaskServlet    | `/api/tasks`    | GET, POST   |

**Note:** Servlet code has been added. Deployment and endpoint testing are pending.

## 🧠 Concepts Demonstrated

- Object-Oriented Programming
- Encapsulation and Inheritance
- Method Overriding
- Java Interfaces
- Exception Handling
- Collections and Generics
- Multithreading
- JDBC Connectivity
- SQL Database Operations
- Java Swing GUI Development
- Servlet Fundamentals

## 📸 Project Demonstration

The project demonstration includes the following application screens:

1. Login Screen
2. Admin Dashboard
3. Project Manager Dashboard
4. Team Member Dashboard
5. Task Assignment
6. My Tasks
7. Task Status Update
8. MySQL Users Table
9. MySQL Projects Table
10. MySQL Tasks Table

**Presentation:** Add the actual project screenshots to the Review 1 PowerPoint presentation.

## 🔮 Future Improvements

- Stronger authentication and password security
- More complete database integration
- Improved input validation and error handling
- Project progress reports and analytics
- Enhanced desktop user interface
- Deployment and testing of Servlet endpoints

## 👨‍💻 Team Code Trinity

**University:** Galgotias University
**Course:** B.Tech CSE (Artificial Intelligence)

### Team Members & Work Distribution

| Team Member         | Role                            | Responsibilities                                                                                                             |
| ------------------- | ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| **Yashveer**        | Team Leader & Backend Developer | Project planning, Java application logic, authentication, JDBC connectivity, Servlet implementation, and overall integration |
| **Nishant Kumar**   | GUI Developer                   | Java Swing GUI development, login screen, role-based dashboards, and user interface design                                   |
| **Jitendra Sharma** | Database & Testing              | MySQL database design, users/projects/tasks tables, SQL operations, database testing, and documentation                      |

### Team Collaboration

All team members contributed to the development, integration, and improvement of the Online Project Management Tool.

## 🙌 Acknowledgement

This project was developed as part of our academic learning to apply Java programming, database management, object-oriented design, and desktop application development concepts in a practical project.

---

\<p align="center">   \<strong>Made with Java by Team Code Trinity\</strong>\<br>   Galgotias University \</p>
