CREATE DATABASE IF NOT EXISTS assignment_two;
USE assignment_two;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    course VARCHAR(100) NOT NULL,
    marks DOUBLE NOT NULL
);

INSERT INTO students (name, age, course, marks) VALUES
('Aarav Sharma', 19, 'CSE', 88.5),
('Meera Kapoor', 20, 'AIML', 92.0),
('Kabir Singh', 19, 'CSE', 76.5);
