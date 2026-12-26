Sample student records for Workora Java Task 6 (JDBC)

SQLite:
  sqlite3 school.db < schema_sqlite.sql
  sqlite3 school.db < students_seed.sql

MySQL:
  CREATE DATABASE school;
  USE school;
  SOURCE schema_mysql.sql;
  SOURCE students_seed.sql;

students.csv holds the same 20 students if you would rather import a file.
All names and emails are made up. Keep your database password out of your code and out of GitHub.
