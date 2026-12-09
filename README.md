# Student Management System

A desktop-based Student Management System developed using **Java Swing, MySQL, and JDBC**. The application provides an interactive graphical interface to manage student personal and academic information efficiently.

## Project Overview

The Student Management System simplifies student record management by providing features to add, view, update, delete, and search student information. It uses MySQL for persistent data storage and JDBC for database connectivity.

## Features

- **Student Registration:** Add student details including name, email, phone, gender, age, department, course, year of study, and address.
- **View Records:** Display student information.
- **Update Records:** Modify existing student details.
- **Delete Records:** Remove student records from the database.
- **Search Functionality:** Search for students using available search criteria.
- **Dashboard:** Display student statistics and department information.
- **Input Validation:** Validate user inputs before database operations.
- **CSV Export:** Export student records to a CSV file.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical User Interface |
| MySQL | Database management |
| JDBC | Database connectivity |
| VS Code | Development environment |
| Git & GitHub | Version control |

## Project Structure

```text
StudentManagementSystem/
│
├── src/
│   ├── DBConnection.java
│   ├── Student.java
│   ├── StudentDAO.java
│   ├── Main.java
│   └── StudentManagementGUI.java
│
├── database/
│   └── student_db.sql
│
├── screenshots/
│
├── lib/
│   └── mysql-connector-j-9.4.0/
│
├── README.md
├── .gitignore
├── CONTRIBUTING.md
└── LICENSE
```

## Database Configuration

**Database Name:** `student_db`

**Table Name:** `students`

The database contains the following fields:

- id
- name
- email
- department
- age
- phone
- gender
- course
- year_of_study
- address

## Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/Keerthana2720/Student-Management-System.git
```

### 2. Open the Project

Open the downloaded project folder in Visual Studio Code.

### 3. Configure MySQL

- Start your MySQL Server.
- Open MySQL Workbench.
- Execute the SQL script available in `database/student_db.sql`.
- Configure your MySQL username and password in `DBConnection.java` to match your local database.

### 4. Add MySQL Connector

Ensure MySQL Connector/J 9.4.0 is available in the project's `lib` folder.

### 5. Compile the Java Files

Run the following command from the project root:

```powershell
javac -cp "lib\mysql-connector-j-9.4.0\mysql-connector-j-9.4.0.jar" -d out src\*.java
```

### 6. Run the Application

```powershell
java -cp "out;lib\mysql-connector-j-9.4.0\mysql-connector-j-9.4.0.jar" StudentManagementGUI
```

## Concepts Implemented

- Object-Oriented Programming (OOP)
- CRUD Operations
- JDBC Connectivity
- DAO (Data Access Object) Architecture
- SQL Queries
- Exception Handling
- Java Swing GUI Development

## Future Enhancements

- Admin authentication and role-based access.
- Student attendance management.
- Report generation.
- Improved dashboard analytics.
- Cloud database integration.

## Author

**Keerthana**

## GitHub Repository

[Student Management System](https://github.com/Keerthana2720/Student-Management-System)

## License

This project is licensed under the MIT License.
