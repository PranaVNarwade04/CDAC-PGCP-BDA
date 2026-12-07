show databases;
create database RTUDB;
use RTUDB;

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

-- 1. Table Creation (DDL)
CREATE TABLE RTU (
    RTU_ID VARCHAR(10) PRIMARY KEY,
    LOCATION VARCHAR(50) NOT NULL,
    IP_ADDRESS VARCHAR(15) UNIQUE NOT NULL
);

CREATE TABLE SENSORS (
    SENSOR_ID VARCHAR(10) PRIMARY KEY,
    RTU_ID VARCHAR(10),
    STATUS VARCHAR(10) CHECK (STATUS IN ('ENABLED', 'DISABLED')),
    SENSOR_TYPE VARCHAR(20) NOT NULL,
    REQ_VAL INT NOT NULL,
    CURR_VAL INT,
    FOREIGN KEY (RTU_ID) REFERENCES RTU(RTU_ID) ON DELETE CASCADE
);

CREATE TABLE USERS (
    USER_ID VARCHAR(10) PRIMARY KEY,
    USER_NAME VARCHAR(50) NOT NULL,
    ROLE VARCHAR(20) CHECK (ROLE IN ('MONITOR', 'ADMINISTER'))
);

CREATE TABLE CONTROLLER (
    USER_ID VARCHAR(10),
    SENSOR_ID VARCHAR(10),
    PRIMARY KEY (USER_ID, SENSOR_ID),
    FOREIGN KEY (USER_ID) REFERENCES USERS(USER_ID) ON DELETE CASCADE,
    FOREIGN KEY (SENSOR_ID) REFERENCES SENSORS(SENSOR_ID) ON DELETE CASCADE
);
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

-- 2. Data Insertion (DML)
INSERT INTO RTU (RTU_ID, LOCATION, IP_ADDRESS) VALUES 
('R101', 'BENGALURU', '192.168.0.1'),
('R102', 'MUMBAI', '192.168.0.2'),
('R103', 'CHENNAI', '192.168.0.3'),
('R104', 'NEW DELHI', '192.168.0.4'),
('R105', 'KOLKATA', '192.168.0.5');

INSERT INTO SENSORS (SENSOR_ID, RTU_ID, STATUS, SENSOR_TYPE, REQ_VAL, CURR_VAL) VALUES 
('S801', 'R101', 'ENABLED', 'PRESSURE', 34, 33),
('S802', 'R101', 'ENABLED', 'TEMPERATURE', 98, 90),
('S803', 'R101', 'DISABLED', 'TEMPERATURE', 96, NULL),
('S804', 'R102', 'ENABLED', 'PRESSURE', 30, 32),
('S805', 'R102', 'ENABLED', 'PRESSURE', 36, 32),
('S806', 'R102', 'DISABLED', 'TEMPERATURE', 108, NULL),
('S807', 'R102', 'ENABLED', 'BAROMETER', 750, 660),
('S808', 'R103', 'ENABLED', 'BAROMETER', 780, 690),
('S809', 'R103', 'ENABLED', 'ULTRASONIC', 510, 450),
('S810', 'R104', 'DISABLED', 'ULTRASONIC', 530, NULL),
('S811', 'R104', 'ENABLED', 'PRESSURE', 60, 50);

INSERT INTO USERS (USER_ID, USER_NAME, ROLE) VALUES 
('U501', 'PRAKASH', 'MONITOR'),
('U502', 'PARTHIV', 'ADMINISTER'),
('U503', 'SMITHA', 'ADMINISTER');

INSERT INTO CONTROLLER (USER_ID, SENSOR_ID) VALUES 
('U501', 'S801'), ('U501', 'S804'), ('U501', 'S806'), 
('U502', 'S802'), ('U502', 'S804'), ('U503', 'S805'), 
('U503', 'S806'), ('U501', 'S809'), ('U502', 'S810'), 
('U503', 'S811'), ('U501', 'S807'), ('U503', 'S808'), 
('U502', 'S801'), ('U501', 'S808');

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

desc sensors;
desc users;
desc controller;
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# SIMPLE QUEIRES

# 1.	Fetch details of all the sensors which are disabled
select * from Sensors where STATUS='DISABLED';

#OUTPUT:
# SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- S803	R101	DISABLED	TEMPERATURE	96	
-- S806	R102	DISABLED	TEMPERATURE	108	
-- S810	R104	DISABLED	ULTRASONIC	530	


#-----------------------------------------------------------------------------------------------------------------------------------
#2.	List sensors which are having required value less than current value

select * from sensors where REQ_VAL<CURR_VAL;

#OUTPUT:
# SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- S804	R102	ENABLED	PRESSURE	30	32

#-----------------------------------------------------------------------------------------------------------------------------------
#3. List sensors which are of type TEMPERATURE and required value greater than 96. Sort on required value field.

select * from sensors where SENSOR_TYPE='TEMPERATURE' and REQ_VAL>96;

#OUTPUT:
# SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- S802	R101	ENABLED	TEMPERATURE	98	90
-- S806	R102	DISABLED	TEMPERATURE	108	

#-----------------------------------------------------------------------------------------------------------------------------------
#4.	List sensors which has no current values

select * from sensors where CURR_VAL is NULL;

# SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- S803	R101	DISABLED	TEMPERATURE	96	 NULL
-- S806	R102	DISABLED	TEMPERATURE	108	 NULL
-- S810	R104	DISABLED	ULTRASONIC	530	 NULL

#-----------------------------------------------------------------------------------------------------------------------------------
# 5.List all sensors which are of type TEMPERATURE & PRESSURE

select SENSOR_ID from sensors where Sensor_Type in ('PRESSURE','TEMPERATURE');

# SENSOR_ID
-- S801
-- S802
-- S803
-- S804
-- S805
-- S806
-- S811

#-----------------------------------------------------------------------------------------------------------------------------------
# 6.List sensors with rtu_id 102 and sensor type pressure and required value greater than 30.

select SENSOR_ID from sensors where RTU_ID='R102' and SEnsor_Type='PRESSURE' and REQ_VAL>30;

# SENSOR_ID
-- S805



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


#-----------------------------------------------------------------------------------------------------------------------------------
# showing all data
select * from EMP;

#-----------------------------------------------------------------------------------------------------------------------------------
# 1.	List the emp whose salary between 1200 and 1600.

select * from emp where SAL between 1200 and 1600;

#-----------------------------------------------------------------------------------------------------------------------------------
#2.	List the emp where job title is not CLERK, SALESMAN.

select EMPNO from emp where JOB not in ('CLERK', 'SALESMAN');

#-----------------------------------------------------------------------------------------------------------------------------------
# 3.	List the details of employee whose name has second letter as D.

select EMPNO,ENAME,JOB,DEPTNO  from EMP where ENAME like '_D%';

#-----------------------------------------------------------------------------------------------------------------------------------
# 4.	Select the dept details where deptno is not 10. 

select EMPNO,ENAME,JOB,DEPTNO from EMP where deptno <> 10;

#-----------------------------------------------------------------------------------------------------------------------------------
# 5.	Select the name and deptno of employee whose name starting with ‘J’ or ‘S’ and not in dept 20 or 30.

select EMPNO,ENAME from emp where (ENAME like 'J%') or (ENAME like 'S%') and ( deptno NOT in (20,30));

#-----------------------------------------------------------------------------------------------------------------------------------
#6.	Select the dept having 5 characters in name ending with S.

select ENAME,DEPTNO from emp where length(ENAME)=5 and ENAME like '%S';
# or can do with other table

select DNAME from DEPT where length(DNAME)=5 and DNAME like '%S';

#-----------------------------------------------------------------------------------------------------------------------------------
# 7.	List the depts which are located in DALLAS or BOSTON.

select DNAME from DEPT where LOC in ('DALLAS','BOSTON');  

#-----------------------------------------------------------------------------------------------------------------------------------
#8.	List the lowsal and highsal from the salgrade table.

select LOSAL,HISAL  from  salgrade;

#-----------------------------------------------------------------------------------------------------------------------------------
#9.	List the grade where the low salary is between 1400 and 2500.

select GRADE from salgrade where LOSAL between 1400 and 2500;

#-----------------------------------------------------------------------------------------------------------------------------------
#10.	List the grade where high salary between 2000 and 5000.

select GRADE from salgrade where HISAL between 2000 and 5000;

#-----------------------------------------------------------------------------------------------------------------------------------
#-----------------------------------------------------------------------------------------------------------------------------------

# REVISION OF DAY 2

select * from CONTROLLER;
select * from users;
select * from sensors;

desc sensors;
 
# Trying Deleting Parent Table's content with various contrains
# we have cascate on both update and delete on foreign key of user_id and sensor_id

# Check before delete
select * from controller where user_id='U501';

# Deleting the Child valuee(it should be deleted from parent value, sad)
delete from controller where USER_ID='U501';

# Checking if it is deleted or not
select * from controller where user_id='U501'; # Deleted successfully

# Parent table shouldnt be affected by this
select user_id from users where user_id='U501'; # True not affected

# Now deleting from Parent table and seeing its impact in child table (Cascade)
select user_id from controller where user_id='U503' and Sensor_id='S801';

# Before deleting check it in parent table
select sensor_id from sensors where sensor_id='S801';

# Now deleting this from parent table which is user or sensor
delete from sensors where sensor_id='S801';

# Checking if deleted successfully
select sensor_id from sensors where sensor_id='S801'; # YES

# Now seeing its impact on child table
select * from controller; # YEP also deleted from here

# Lets check users schema and lets try to update something and see its impact in child table
desc users;
select * from users;

# Lets now try to update
update users set USER_ID='U504' where USER_Name = 'smitha'; # safe mode on?
