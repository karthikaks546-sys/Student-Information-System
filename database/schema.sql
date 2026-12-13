-- Run this file in MySQL Workbench or the MySQL command line.
CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    usn        VARCHAR(20)  NOT NULL UNIQUE,
    email      VARCHAR(100) NOT NULL,
    branch     VARCHAR(50)  NOT NULL,
    semester   INT          NOT NULL
);

-- Optional sample data
INSERT IGNORE INTO students VALUES (1, 'Asha Rao', '1DS24CS001', 'asha@example.com', 'CSE', 3);
INSERT IGNORE INTO students VALUES (2, 'Ravi Kumar', '1DS24EC002', 'ravi@example.com', 'ECE', 3);
