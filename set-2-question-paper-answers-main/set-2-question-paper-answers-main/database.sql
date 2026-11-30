CREATE DATABASE company_db;
USE company_db;

CREATE TABLE employees (
    employee_id INT,
    employee_name VARCHAR(20),
    designation VARCHAR(20),
    department VARCHAR(20),
    salary DOUBLE
);

INSERT INTO employees
VALUES (101, 'Teja', 'Developer',
        'Software Developer', 100000);

SELECT * FROM employees WHERE salary > 30000;

DELETE FROM employees
WHERE employee_id = 105;