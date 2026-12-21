CREATE DATABASE company;
USE company;

CREATE TABLE Department (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50),
    location VARCHAR(50)
);

CREATE TABLE Employee (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(50),
    dept_id INT,
    salary DECIMAL(10,2),
    hire_date DATE,
    manager_id INT,
    FOREIGN KEY (dept_id)
        REFERENCES Department(dept_id)
);

INSERT INTO Department VALUES
(10, 'IT', 'Pune'),
(20, 'HR', 'Mumbai'),
(30, 'Finance', 'Delhi'),
(40, 'Sales', 'Pune'),
(50, 'Research', 'Bangalore');

INSERT INTO Employee VALUES
(101, 'Amit', 10, 75000, '2022-01-10', NULL),
(102, 'Neha', 20, 45000, '2023-03-15', 105),
(103, 'Rahul', 10, 60000, '2024-06-20', 101),
(104, 'Priya', 30, 55000, '2023-07-12', 106),
(105, 'Rohit', 20, 70000, '2021-05-18', NULL),
(106, 'Sneha', 30, 85000, '2020-02-25', NULL),
(107, 'Karan', 40, 40000, '2024-09-10', 109),
(108, 'Pooja', 10, 60000, '2023-11-05', 101),
(109, 'Vikas', 40, 65000, '2022-08-15', NULL),
(110, 'Anjali', NULL, 35000, '2025-01-01', NULL);

# Find employees receiving the second-highest distinct salary in each department.

desc Employee;

select *,row_number() over partition by(dept_id) from Employee where rnk in
(2);




