-- Student Management System
-- Author: Gulshan Kumar Paswan

CREATE DATABASE IF NOT EXISTS college_db;
USE college_db;

CREATE TABLE students (
                          id INT PRIMARY KEY AUTO_INCREMENT,
                          name VARCHAR(50) NOT NULL,
                          age INT,
                          course VARCHAR(50),
                          marks INT
);

-- Insert Sample Data
INSERT INTO students (name, age, course, marks) VALUES
('Gulshan Kumar', 22, 'Java', 95),
('Rahul Sharma', 21, 'Python', 88),
('Priya Singh', 20, 'SQL', 92);

-- Show All Students
SELECT * FROM students;

-- Show Topper
SELECT name, marks FROM students ORDER BY marks DESC LIMIT 1;