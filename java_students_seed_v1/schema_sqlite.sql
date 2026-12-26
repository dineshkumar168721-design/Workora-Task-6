-- Workora Java Task 6: students table for SQLite
CREATE TABLE students (
    id INTEGER PRIMARY KEY,           -- SQLite fills this in for you
    roll_no VARCHAR(12) NOT NULL UNIQUE,
    full_name VARCHAR(80) NOT NULL,
    course VARCHAR(60) NOT NULL,
    study_year INTEGER NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    cgpa DECIMAL(4,2)
);
