#1. NULL + Pattern Filter: List ENAME, JOB, and SAL of employees who do not receive any commission (COMM is NULL) and whose name starts with 'S' or 'A'

use LabPratice;
show TABLES;

desc EMP;
SELECT ENAME,JOB,SAL from EMP where((COMM IS NULL) AND (ENAME LIKE 'S%' OR ENAME LIKE 'A%'));

#----------------------------------------------------------------------------------------------------------------------------------------------------------------------

# 2.Calculated Column + IFNULL: Display ENAME, SAL, COMM, and total monthly compensation 
# (SAL + COMM, treating NULL commission as 0) aliased as TOTAL_PAY, sorted highest first.

SELECT ENAME,SAL,COMM,(SAL+IFNULL(COMM,0)) AS TOTAL_PAY FROM EMP;

SELECT ENAME, SAL, COMM, (SAL + IFNULL(COMM, 0)) AS TOTAL_PAY 
FROM EMP 
ORDER BY TOTAL_PAY DESC;

#----------------------------------------------------------------------------------------------------------------------------------------------------------------------

# GROUP BY + HAVING: Display DEPTNO, employee count, 
# and total salary for each department having more than 4 employees, excluding department 10.

desc EMP;

# SELECT DEPTNO,count(*) as Employee_Count,sum(SAL) from EMP WHERE(Employee_Count>4 and DEPTNO<>10);


SELECT DEPTNO,count(*) as Employee_Count,sum(SAL)
from EMP 
where DEPTNO<>10
GROUP BY(DEPTNO)
HAVING Employee_Count>4;

#----------------------------------------------------------------------------------------------------------------------------------------------------------------------

# INNER JOIN + Aggregation: List DEPTNO, DNAME, and average salary (AVG_SAL) for each department.

desc EMP;
desc Dept;

SELECT d.DeptNo,d.DeptName,avg(e.SAL)
from EMP e INNER JOIN Dept d ON(d.DeptNo=e.DEPTNO)
group by d.DeptNo;

#----------------------------------------------------------------------------------------------------------------------------------------------------------------------

# LEFT JOIN (Empty Department Trap): List all departments (DEPTNO, DNAME) along with their
-- employee count—including departments that have 0 employees (like OPERATIONS).

SELECT d.DeptNo,d.DeptName,count(e.EMPNO) as countEmp
from Dept d LEFT JOIN EMP e
on (e.DEPTNO=d.DeptNo)
group by d.DeptNo;

#----------------------------------------------------------------------------------------------------------------------------------------------------------------------


# Self-Join (EMP + MGR): Display each employee's name 
# (EMP_NAME) alongside their manager's name (MGR_NAME). (Hint: join EMP e to EMP m on e.MGR = m.EMPNO.)

desc EMP;
desc Dept;

SELECT e.EMPNO,e.ENAME,m.EMPNO as ManagerNo,m.ENAME as  ManagerName
FROM EMP e INNER JOIN EMP m
on e.EMPNO=m.MGR;

show tables;
#----------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Non-Equi Join (SALGRADE): Display ENAME, SAL, and their salary GRADE by joining EMP and SALGRADE (SAL BETWEEN LOSAL AND HISAL).

desc SALGRADE;
SELECT * from SALGRADE;

SELECT ENAME,SAL,GRADE
FROM EMP e inner JOIN SALGRADE s
on e.SAL BETWEEN s.LOSAL AND s.HISAL;

#----------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Subquery / Top-N: Find the ENAME and SAL of the employee(s) earning the second highest salary (without hardcoding 3000).

create view rankedView AS
select *,ROW_NUMBER() OVER(order by SAL DESC) as rnk from EMP;

select ENAME,SAL from rankedView
where rnk=2;


