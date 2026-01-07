# Student Insert – JDBC Oracle 10g

### This Java program inserts student records (ID, Name, Age) into the “students” table in Oracle 10g using JDBC.

## Requirements
• Oracle 10g Database
• students table with columns: id (NUMBER), name (VARCHAR2(50)), age (NUMBER)
• Oracle JDBC Driver (ojdbc jar)

## What the Program Does
• Takes input from the user through console
• Connects Java application to Oracle database
• Inserts data using PreparedStatement
• Displays success message after insertion

## How to Run
1.	Add Oracle JDBC jar to project
2.	Update database username and password in code
3.	Run the Java program
4.	Enter roll number, name, and age
5.	Verify insertion using SQL: SELECT * FROM students;

## Output
1 row(s) inserted successfully