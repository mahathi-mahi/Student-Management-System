# Student Management System (Java + MySQL)

Simple console app with CRUD using JDBC.

## Setup
1. Create DB and table:
   ```sql
   CREATE DATABASE student_db;
   USE student_db;
   CREATE TABLE students (
     id INT PRIMARY KEY AUTO_INCREMENT,
     name VARCHAR(100) NOT NULL,
     email VARCHAR(100) NOT NULL
   );
   ```
   Or run `student_db.sql`.
2. Update MySQL username/password in `DBUtil.java`.
3. Compile & run:
   ```bash
   javac -cp .;mysql-connector-j.jar src/DBUtil.java src/StudentManagementSystem.java
   java -cp .;mysql-connector-j.jar src.StudentManagementSystem
   ```
   (Use `:` instead of `;` on macOS/Linux)
