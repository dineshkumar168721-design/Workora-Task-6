# Roll Book – Student Records with JDBC

A Java-based Student Record Management System using JDBC and SQLite. This application allows users to list, find, search, add, update and delete student records through a simple terminal menu.

**Internship:** Workora Java Development  
**Task:** Task 6 – Student Records with JDBC  
**Status:** Completed

## Features

- List all student records.
- Find a student using their roll number.
- Search students by name.
- Add new student records.
- Update existing student details.
- Delete student records.
- Automatically create the students table on the first run.
- Insert 20 sample student records during initial setup.
- Support SQLite by default and MySQL optionally.
- Use PreparedStatement for database queries.
- Close database resources using try-with-resources.
- Use database transactions to prevent incomplete initial setup.

## Technologies Used

- Java 21
- JDBC (Java Database Connectivity)
- SQLite
- SQLite JDBC Driver
- SQL
- MySQL support

## Project Structure

```text
starter/
│
├── java_students_seed_v1/
│
├── lib/
│   └── sqlite-jdbc-3.54.1.0.jar
│
├── out/
│
├── Check.java
├── Database.java
├── Student.java
├── StudentDao.java
├── RollBook.java
├── README.md
└── .gitignore
```

The `out` folder and `school.db` database file are generated when building and running the application.

## Requirements

- JDK 17 or newer.
- SQLite JDBC Driver.
- VS Code or any Java IDE.
- Windows, macOS or Linux.

## Database Setup

### SQLite JDBC Driver

Download the SQLite JDBC driver:

https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.54.1.0/sqlite-jdbc-3.54.1.0.jar

Place the downloaded JAR file inside the `lib` folder.

### First Run

The application uses SQLite by default.

On the first run:

1. Connects to the SQLite database.
2. Creates the `school.db` database file.
3. Creates the `students` table.
4. Inserts 20 sample student records.
5. Displays the Roll Book menu.

All initial database setup operations are performed inside one transaction.

## Build and Run

Open the terminal inside the `starter` folder.

### Step 1: Compile the Java Files

**Windows PowerShell:**

```powershell
javac -d out -cp "lib/*" *.java
```

### Step 2: Run the Application

**Windows:**

```powershell
java -cp "out;lib/*" RollBook
```

**macOS / Linux:**

```bash
java -cp "out:lib/*" RollBook
```

## Menu Options

| Option | Operation |
|---|---|
| 1 | List all students |
| 2 | Find a student |
| 3 | Search students by name |
| 4 | Add a student |
| 5 | Update student details |
| 6 | Delete a student |
| 0 | Quit application |

## Database Design

The application uses a database table named `students`.

| Column | Data Type | Description |
|---|---|---|
| id | INTEGER | Primary key |
| roll_no | VARCHAR(12) | Unique student roll number |
| full_name | VARCHAR(80) | Student's full name |
| course | VARCHAR(60) | Course name |
| study_year | INTEGER | Current study year |
| email | VARCHAR(120) | Unique student email |
| cgpa | DECIMAL(4,2) | Student CGPA |

## MySQL Configuration (Optional)

The application can also be configured to use MySQL.

Set these environment variables before running the application:

- `STUDENTS_DB_URL`
- `STUDENTS_DB_USER`
- `STUDENTS_DB_PASSWORD`

Example PowerShell configuration:

```powershell
$env:STUDENTS_DB_URL="jdbc:mysql://localhost:3306/school"
$env:STUDENTS_DB_USER="your_username"
$env:STUDENTS_DB_PASSWORD="your_password"
```

Place the MySQL Connector/J driver inside the `lib` folder.

Never upload actual database passwords or credentials to GitHub.

## Safe Database Operations

Every database query uses PreparedStatement with placeholders (`?`) for user-provided values. This helps prevent SQL injection by treating user input as data instead of SQL commands.

Try-with-resources automatically closes PreparedStatement and ResultSet objects after use, even when an exception occurs.

The initial database setup uses a transaction. If a SQL statement fails, the transaction is rolled back to prevent incomplete setup.

## Testing

The project includes an automated test program named `Check.java`.

Run the tests using:

```powershell
java -cp "out;lib/*" Check
```

**Final Test Result: 13/13 checks passed.**

### Manual Testing

The following operations were also tested:

- Successfully launched the Roll Book application.
- Verified SQLite database creation.
- Verified students table creation.
- Verified that 20 sample student records were inserted.
- Verified the List option displays student records.

## What I Learned

Through this project, I learned how to connect Java applications with databases using JDBC.

I practised SQL operations such as INSERT, SELECT, UPDATE and DELETE using PreparedStatement.

I also learned about database transactions, exception handling, try-with-resources and automated testing.

## Internship Task Completion

**Organization:** Workora

**Task:** Task 6 – Student Records with JDBC

**Completion Status:** Successfully Completed

**Automated Checks:** 13/13 Passed