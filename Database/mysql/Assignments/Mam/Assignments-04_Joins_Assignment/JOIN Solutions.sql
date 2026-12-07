create database EMPdb;
use EMPdb;
# Creating EMP table for next set of questions

-- 1. Create and populate the DEPT table
CREATE TABLE DEPT (
    DEPTNO INT PRIMARY KEY,
    DNAME VARCHAR(14),
    LOC VARCHAR(13)
);

INSERT INTO DEPT (DEPTNO, DNAME, LOC) VALUES
(10, 'ACCOUNTING', 'NEW YORK'),
(20, 'RESEARCH', 'DALLAS'),
(30, 'SALES', 'CHICAGO'),
(40, 'OPERATIONS', 'BOSTON');

-- 2. Create and populate the EMP table
CREATE TABLE EMP (
    EMPNO INT PRIMARY KEY,
    ENAME VARCHAR(10),
    JOB VARCHAR(9),
    MGR INT,
    HIREDATE DATE,
    SAL INT,
    COMM INT,
    DEPTNO INT,
    FOREIGN KEY (DEPTNO) REFERENCES DEPT(DEPTNO)
);

INSERT INTO EMP (EMPNO, ENAME, JOB, MGR, HIREDATE, SAL, COMM, DEPTNO) VALUES
(7369, 'SMITH',  'CLERK',     7902, '1980-12-17', 800,  NULL, 20),
(7499, 'ALLEN',  'SALESMAN',  7698, '1981-02-20', 1600, 300,  30),
(7521, 'WARD',   'SALESMAN',  7698, '1981-02-22', 1250, 500,  30),
(7566, 'JONES',  'MANAGER',   7839, '1981-04-02', 2975, NULL, 20),
(7654, 'MARTIN', 'SALESMAN',  7698, '1981-09-28', 1250, 1400, 30),
(7698, 'BLAKE',  'MANAGER',   7839, '1981-05-01', 2850, NULL, 30),
(7782, 'CLARK',  'MANAGER',   7839, '1981-06-09', 2450, NULL, 10),
(7788, 'SCOTT',  'ANALYST',   7566, '1987-04-19', 3000, NULL, 20),
(7839, 'KING',   'PRESIDENT', NULL, '1981-11-17', 5000, NULL, 10),
(7844, 'TURNER', 'SALESMAN',  7698, '1981-09-08', 1500, 0,    30),
(7876, 'ADAMS',  'CLERK',     7788, '1987-05-23', 1100, NULL, 20),
(7900, 'JAMES',  'CLERK',     7698, '1981-12-03', 950,  NULL, 30),
(7902, 'FORD',   'ANALYST',   7566, '1981-12-03', 3000, NULL, 20),
(7934, 'MILLER', 'CLERK',     7782, '1982-01-23', 1300, NULL, 10);

-- 3. Create and populate the SALGRADE table
CREATE TABLE SALGRADE (
    GRADE INT PRIMARY KEY,
    LOSAL INT,
    HISAL INT
);

INSERT INTO SALGRADE (GRADE, LOSAL, HISAL) VALUES
(1, 700, 1200),
(2, 1201, 1400),
(3, 1401, 2000),
(4, 2001, 3000),
(5, 3001, 9999);

desc SALGRADE;
desc EMP;
desc Dept;

#-----------------------------------------------------------------------------------------------------------------------------------------------------------------
--     1. List  deptno, dname along with total salary in each department.
Select d.deptno,d.dname,sum(e.sal) dsal from Dept d 
join emp e on e.deptno = d.deptno 
group by deptno;

# deptno	dname	dsal
-- 10	ACCOUNTING	8750
-- 20	RESEARCH	10875
-- 30	SALES		9400
#-----------------------------------------------------------------------------------------------------------------------------------------------------------------

--     2. List details from emp, dept and salgrade table excluding clerks and employees with grade 1. Order on their names.
select *
from emp e join dept d on d.deptno =e.deptno 
join salgrade s ON sal between s.LOSAL and s.HISAL 
WHERE GRADE!=1 AND JOB!='CLERK' ORDER BY ENAME;

# EMPNO	ENAME	JOB	MGR	HIREDATE	SAL	COMM	DEPTNO	DEPTNO	DNAME	LOC	GRADE	LOSAL	HISAL
-- 7499	ALLEN	SALESMAN	7698	1981-02-20	1600	300	30	30	SALES	CHICAGO	3	1401	2000
-- 7698	BLAKE	MANAGER	7839	1981-05-01	2850		30	30	SALES	CHICAGO	4	2001	3000
-- 7782	CLARK	MANAGER	7839	1981-06-09	2450		10	10	ACCOUNTING	NEW YORK	4	2001	3000
-- 7902	FORD	ANALYST	7566	1981-12-03	3000		20	20	RESEARCH	DALLAS	4	2001	3000
-- 7566	JONES	MANAGER	7839	1981-04-02	2975		20	20	RESEARCH	DALLAS	4	2001	3000
-- 7839	KING	PRESIDENT		1981-11-17	5000		10	10	ACCOUNTING	NEW YORK	5	3001	9999
-- 7654	MARTIN	SALESMAN	7698	1981-09-28	1250	1400	30	30	SALES	CHICAGO	2	1201	1400
-- 7788	SCOTT	ANALYST	7566	1987-04-19	3000		20	20	RESEARCH	DALLAS	4	2001	3000
-- 7844	TURNER	SALESMAN	7698	1981-09-08	1500	0	30	30	SALES	CHICAGO	3	1401	2000
-- 7521	WARD	SALESMAN	7698	1981-02-22	1250	500	30	30	SALES	CHICAGO	2	1201	1400
#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
--     3. List employee with grade 3 or 4.

select e.* from emp e
join salgrade s on (e.sal between s.losal and s.hisal)
where grade in (3,4);

# solution:
-- 7499	ALLEN	SALESMAN	7698	1981-02-20	1600	300	30
-- 7566	JONES	MANAGER	7839	1981-04-02	2975		20
-- 7698	BLAKE	MANAGER	7839	1981-05-01	2850		30
-- 7782	CLARK	MANAGER	7839	1981-06-09	2450		10
-- 7788	SCOTT	ANALYST	7566	1987-04-19	3000		20
-- 7844	TURNER	SALESMAN	7698	1981-09-08	1500	0	30
-- 7902	FORD	ANALYST	7566	1981-12-03	3000		20


#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
--     4. List employees located in dallas.

select e.* from emp e 
join DEPT d on e.deptno=d.deptno
where loc='dallas'; 

# Solution:
-- 7369	SMITH	CLERK	7902	1980-12-17	800		20
-- 7566	JONES	MANAGER	7839	1981-04-02	2975		20
-- 7788	SCOTT	ANALYST	7566	1987-04-19	3000		20
-- 7876	ADAMS	CLERK	7788	1987-05-23	1100		20
-- 7902	FORD	ANALYST	7566	1981-12-03	3000		20


#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
--     5. List employee and department details for department 30 and 40.

select * from emp e
join DEPT d on e.deptno=d.deptno
where e.deptno=30 or e.deptno=40;

#Solution
# EMPNO	ENAME	JOB	MGR	HIREDATE	SAL	COMM	DEPTNO	DEPTNO	DNAME	LOC
-- 7499	ALLEN	SALESMAN	7698	1981-02-20	1600	300	30	30	SALES	CHICAGO
-- 7521	WARD	SALESMAN	7698	1981-02-22	1250	500	30	30	SALES	CHICAGO
-- 7654	MARTIN	SALESMAN	7698	1981-09-28	1250	1400	30	30	SALES	CHICAGO
-- 7698	BLAKE	MANAGER	7839	1981-05-01	2850		30	30	SALES	CHICAGO
-- 7844	TURNER	SALESMAN	7698	1981-09-08	1500	0	30	30	SALES	CHICAGO
-- 7900	JAMES	CLERK	7698	1981-12-03	950		30	30	SALES	CHICAGO


#---------------------------------------------------------------------------------------------------------------------------------------------------------------
--     6. List all employees who earn less than their managers. List their managers details also.

select e.empno,e.ename,e.sal as Employee_Salary,m.ename as Manager,m.sal as Manager_Salary from emp e
join emp m on e.mgr=m.empno
where e.sal<m.sal;

#Solution
# empno	ename	Employee_Salary	Manager	Manager_Salary
-- 7369	SMITH	800	FORD	3000
-- 7499	ALLEN	1600	BLAKE	2850
-- 7521	WARD	1250	BLAKE	2850
-- 7566	JONES	2975	KING	5000
-- 7654	MARTIN	1250	BLAKE	2850
-- 7698	BLAKE	2850	KING	5000
-- 7782	CLARK	2450	KING	5000
-- 7844	TURNER	1500	BLAKE	2850
-- 7876	ADAMS	1100	SCOTT	3000
-- 7900	JAMES	950	BLAKE	2850
-- 7934	MILLER	1200	CLARK	2450


#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
--     7. Find all employees who joined the company before their manager.

select e.empno,e.ename,e.HIREDATE as Emp_Join ,m.empno as Manager_empno,m.ename,m.HIREDATE as Manager_Join
from emp e join emp m on e.mgr=m.empno
where e.hiredate<m.hiredate;

# empno	ename	Emp_Join	Manager_empno	ename	Manager_Join
-- 7369	SMITH	1980-12-17	7902	FORD	1981-12-03
-- 7499	ALLEN	1981-02-20	7698	BLAKE	1981-05-01
-- 7521	WARD	1981-02-22	7698	BLAKE	1981-05-01
-- 7566	JONES	1981-04-02	7839	KING	1981-11-17
-- 7698	BLAKE	1981-05-01	7839	KING	1981-11-17
-- 7782	CLARK	1981-06-09	7839	KING	1981-11-17

#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#JOINS(RTU-DB)

show databases;
use rtudb;

show tables;

desc controller;
desc rtu;
desc sensors;
desc users;

#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# 1. Display RTU details along with sensor details for all RTU's

select * from rtu r
join sensors s on r.rtu_id=s.rtu_id;

#SOL:
# RTU_ID	LOCATION	IP_ADDRESS	SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- R101	BENGALURU	192.168.0.1	S801	R101	ENABLED	PRESSURE	34	33
-- R101	BENGALURU	192.168.0.1	S802	R101	ENABLED	TEMPERATURE	98	90
-- R101	BENGALURU	192.168.0.1	S803	R101	DISABLED	TEMPERATURE	96	
-- R102	MUMBAI	192.168.0.2	S804	R102	ENABLED	PRESSURE	30	32
-- R102	MUMBAI	192.168.0.2	S805	R102	ENABLED	PRESSURE	36	32
-- R102	MUMBAI	192.168.0.2	S806	R102	DISABLED	TEMPERATURE	108	
-- R102	MUMBAI	192.168.0.2	S807	R102	ENABLED	BAROMETER	750	660
-- R103	CHENNAI	192.168.0.3	S808	R103	ENABLED	BAROMETER	780	690
-- R103	CHENNAI	192.168.0.3	S809	R103	ENABLED	ULTRASONIC	510	450
-- R104	NEW DELHI	192.168.0.4	S810	R104	DISABLED	ULTRASONIC	530	
-- R104	NEW DELHI	192.168.0.4	S811	R104	ENABLED	PRESSURE	60	50

#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# 2. Display user details and sensor details controlled by each user.

select * from users u
join controller c on u.user_id=c.user_id
join sensors s on s.sensor_id=c.sensor_id;

#Solution:
-- U501	PRAKASH	MONITOR	U501	S801	S801	R101	ENABLED	PRESSURE	34	33
-- U501	PRAKASH	MONITOR	U501	S804	S804	R102	ENABLED	PRESSURE	30	32
-- U501	PRAKASH	MONITOR	U501	S806	S806	R102	DISABLED	TEMPERATURE	108	
-- U501	PRAKASH	MONITOR	U501	S807	S807	R102	ENABLED	BAROMETER	750	660
-- U501	PRAKASH	MONITOR	U501	S808	S808	R103	ENABLED	BAROMETER	780	690
-- U501	PRAKASH	MONITOR	U501	S809	S809	R103	ENABLED	ULTRASONIC	510	450
-- U502	PARTHIV	ADMINISTER	U502	S801	S801	R101	ENABLED	PRESSURE	34	33
-- U502	PARTHIV	ADMINISTER	U502	S802	S802	R101	ENABLED	TEMPERATURE	98	90
-- U502	PARTHIV	ADMINISTER	U502	S804	S804	R102	ENABLED	PRESSURE	30	32
-- U502	PARTHIV	ADMINISTER	U502	S810	S810	R104	DISABLED	ULTRASONIC	530	
-- U503	SMITHA	ADMINISTER	U503	S805	S805	R102	ENABLED	PRESSURE	36	32
-- U503	SMITHA	ADMINISTER	U503	S806	S806	R102	DISABLED	TEMPERATURE	108	
-- U503	SMITHA	ADMINISTER	U503	S808	S808	R103	ENABLED	BAROMETER	780	690
-- U503	SMITHA	ADMINISTER	U503	S811	S811	R104	ENABLED	PRESSURE	60	50

#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
--     3. Display user details and sensor details controlled by each user alongwith RTU details.

select u.*,s.*,r.* from users u 
join controller c on c.user_id=u.user_id
join sensors s on s.sensor_id=c.sensor_id
join rtu r on r.rtu_id=s.rtu_id;

#SOLN
# USER_ID	USER_NAME	ROLE	SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL	RTU_ID	LOCATION	IP_ADDRESS
-- U501	PRAKASH	MONITOR	S801	R101	ENABLED	PRESSURE	34	33	R101	BENGALURU	192.168.0.1
-- U501	PRAKASH	MONITOR	S804	R102	ENABLED	PRESSURE	30	32	R102	MUMBAI	192.168.0.2
-- U501	PRAKASH	MONITOR	S806	R102	DISABLED	TEMPERATURE	108		R102	MUMBAI	192.168.0.2
-- U501	PRAKASH	MONITOR	S807	R102	ENABLED	BAROMETER	750	660	R102	MUMBAI	192.168.0.2
-- U501	PRAKASH	MONITOR	S808	R103	ENABLED	BAROMETER	780	690	R103	CHENNAI	192.168.0.3
-- U501	PRAKASH	MONITOR	S809	R103	ENABLED	ULTRASONIC	510	450	R103	CHENNAI	192.168.0.3
-- U502	PARTHIV	ADMINISTER	S801	R101	ENABLED	PRESSURE	34	33	R101	BENGALURU	192.168.0.1
-- U502	PARTHIV	ADMINISTER	S802	R101	ENABLED	TEMPERATURE	98	90	R101	BENGALURU	192.168.0.1
-- U502	PARTHIV	ADMINISTER	S804	R102	ENABLED	PRESSURE	30	32	R102	MUMBAI	192.168.0.2
-- U502	PARTHIV	ADMINISTER	S810	R104	DISABLED	ULTRASONIC	530		R104	NEW DELHI	192.168.0.4
-- U503	SMITHA	ADMINISTER	S805	R102	ENABLED	PRESSURE	36	32	R102	MUMBAI	192.168.0.2
-- U503	SMITHA	ADMINISTER	S806	R102	DISABLED	TEMPERATURE	108		R102	MUMBAI	192.168.0.2
-- U503	SMITHA	ADMINISTER	S808	R103	ENABLED	BAROMETER	780	690	R103	CHENNAI	192.168.0.3
-- U503	SMITHA	ADMINISTER	S811	R104	ENABLED	PRESSURE	60	50	R104	NEW DELHI	192.168.0.4

#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
--     4. List how many sensors are controlled by each user. Display user_name and count. Sort on count.

select u.user_id,count(s.sensor_id) from users u
join controller c on c.user_id=u.user_id
join sensors s on s.sensor_id=c.sensor_id
group by u.user_id;

# SOL:
# user_id	count(s.sensor_id)
-- U501		6
-- U502		4
-- U503		4

#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
--     5. Display user details who are controlling sensor_type TEMPERATURE

select u.*,s.sensor_id,s.sensor_Type from users u 
join controller c on u.user_id=c.user_id
join sensors s on s.sensor_id=c.sensor_id
where sensor_type='TEMPERATURE';

#SOL:
# USER_ID	USER_NAME	ROLE	sensor_id	sensor_Type
-- U501	PRAKASH	MONITOR	S806	TEMPERATURE
-- U502	PARTHIV	ADMINISTER	S802	TEMPERATURE
-- U503	SMITHA	ADMINISTER	S806	TEMPERATURE

#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
--     6. Display user details that is controlling sensor S801 along with sensor details and location.

select u.*,s.*,r.LOCATION from users u 
join controller c on c.user_id=u.user_id
join sensors s on s.sensor_id=c.sensor_id
join rtu r on r.rtu_id=s.rtu_id
where s.sensor_id='S801';

#SOL:
# USER_ID	USER_NAME	ROLE	SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL	LOCATION
-- U501	PRAKASH	MONITOR	S801	R101	ENABLED	PRESSURE	34	33	BENGALURU
-- U502	PARTHIV	ADMINISTER	S801	R101	ENABLED	PRESSURE	34	33	BENGALURU

#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
