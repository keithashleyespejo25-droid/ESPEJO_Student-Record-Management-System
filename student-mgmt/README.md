# Student Record Management System

This is a JavaFX CRUD application connected to a PostgreSQL database.

## Prerequisites
- Java 11 or higher
- Maven
- PostgreSQL

## Database Setup
1. Open PostgreSQL or pgAdmin.
2. Create the database:
   ```sql
   CREATE DATABASE studentdb;
   ```
3. Create the `students` table:
   ```sql
   CREATE TABLE students (
      id SERIAL PRIMARY KEY,
      name VARCHAR(100),
      course VARCHAR(50),
      year_level VARCHAR(50)
   );
   ```

## Configuration
Before running, update the database credentials in `src/main/java/com/example/studentmgmt/DBConnection.java`:
```java
return DriverManager.getConnection(
    "jdbc:postgresql://localhost:5432/studentdb",
    "postgres",
    "your_password"
);
```

## How to Run
1. Navigate to the project root directory.
2. Run the following command:
   ```bash
   mvn javafx:run
   ```

## Features
- Add new student records
- Display all records in a table
- Update selected student record
- Delete selected student record
- Clear input fields
