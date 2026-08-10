# JDBC Basic Concepts

A beginner-friendly Java project demonstrating the fundamental concepts of **JDBC (Java Database Connectivity)** using **Java, Maven, and MySQL**.

## 📌 About

This project covers the basics of connecting a Java application with a MySQL database using JDBC.

It demonstrates how to:

* Establish a database connection
* Execute SQL queries
* Retrieve data using `ResultSet`
* Use `PreparedStatement`
* Insert, update, and delete records
* Handle SQL exceptions
* Close database resources properly

## 🛠️ Technologies Used

* **Java**
* **JDBC**
* **MySQL**
* **Maven**
* **IntelliJ IDEA**

## 📂 Project Structure

```text
JDBC/
├── pom.xml
├── .gitignore
└── src/
    └── main/
        ├── java/
        │   └── org/
        │       └── example/
        │           └── App.java
        └── resources/
```

## 🔗 JDBC Workflow

```text
Java Application
       ↓
   JDBC API
       ↓
 JDBC Driver
       ↓
   MySQL DB
```

## 🚀 How to Run

### 1. Clone the repository

```bash
git clone git@github.com:deepith-18/JDBC.git
```

### 2. Open the project

Open the project in IntelliJ IDEA or another Java IDE.

### 3. Configure MySQL

Create your database and required tables in MySQL.

Example:

```sql
CREATE DATABASE jdbc_db;

USE jdbc_db;
```

Update your Java connection details:

```java
String url = "jdbc:mysql://localhost:3306/jdbc_db";
String username = "root";
String password = "your_password";
```

### 4. Add MySQL JDBC Driver

The project uses the MySQL Connector/J dependency through Maven.

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.3.0</version>
</dependency>
```

### 5. Run the application

Run:

```text
App.java
```

## 📚 Concepts Covered

| Concept             | Description                                |
| ------------------- | ------------------------------------------ |
| `Connection`        | Establishes a connection with the database |
| `Statement`         | Executes SQL statements                    |
| `PreparedStatement` | Executes parameterized SQL queries         |
| `ResultSet`         | Stores data returned from SELECT queries   |
| `SQLException`      | Handles database-related exceptions        |
| `DriverManager`     | Creates database connections               |

## 🎯 Learning Goal

The purpose of this repository is to understand the fundamentals of **JDBC and database connectivity in Java**, which forms an important foundation for Java backend development.

## 👨‍💻 Author

**Deepith N**

GitHub: [deepith-18](https://github.com/deepith-18)
