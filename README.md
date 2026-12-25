# Student Management System

This is a simple Student Management System that I built using Java, JDBC and MySQL. The main aim of this project was to understand how Java applications interact with a database and how basic CRUD operations work.

## Features

The application currently supports the following operations:

- Add a new student
- View all students
- Search for a student using their ID
- Update student details
- Delete a student record
- Search students based on their branch

## Technologies Used

- Java
- MySQL
- JDBC
- Maven

## Project Structure

```text
StudentManagementSystem/
├── src/
│   └── main/
│       └── java/
│           └── com/studentmanagement/
│               ├── Main.java
│               ├── Student.java
│               ├── StudentDAO.java
│               └── DBConnection.java
├── pom.xml
└── README.md
```

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Make sure MySQL is installed and running.
4. Create the required database and configure the database credentials using environment variables.
5. Let Maven download the required dependencies.
6. Run `Main.java` to start the application.

## What I Learned

While working on this project, I got to practise Java programming, connecting Java with MySQL using JDBC, performing CRUD operations and organising code into different classes.

## Author

Atherva Mishra
