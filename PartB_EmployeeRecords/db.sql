CREATE DATABASE companydb;
USE companydb;

CREATE TABLE employees (
  id INT PRIMARY KEY,
  name VARCHAR(50),
  salary DOUBLE
);

INSERT INTO employees VALUES (101, 'Alice', 60000), (102, 'Bob', 55000), (103, 'Carol', 70000);