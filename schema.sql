-- Create the database if it doesn't exist
CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

-- 1. Create Students Table
CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    course VARCHAR(100) NOT NULL
);

-- 2. Create Grades Table linked via Foreign Key
CREATE TABLE IF NOT EXISTS academic_records (
    record_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    subject VARCHAR(50) NOT NULL,
    grade VARCHAR(5) NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE
);

-- Insert sample mock records for data validation testing
INSERT INTO students (name, email, course) VALUES 
('Anish Kumar', 'anish@vels.edu', 'Computer Science'),
('Rahul Sharma', 'rahul@vels.edu', 'Information Technology');

INSERT INTO academic_records (student_id, subject, grade) VALUES 
(1, 'Java Programming', 'A+'),
(1, 'Database Systems', 'A'),
(2, 'Java Programming', 'B');