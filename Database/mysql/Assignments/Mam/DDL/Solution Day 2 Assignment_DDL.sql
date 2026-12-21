# Creating Database and using it
create database Assignment2;
use Assignment2;

# Creating table with its schema
create table RTU(RTU_ID varchar(10) Primary key,LOCATION varchar(10) ,IP_ADDRESS varchar(10) );
select * from RTU;

# Altering the Schema of table
Alter table RTU modify IP_Address varchar(15) unique;

# Checking
select * from RTU;

# Adding Data
insert into RTU values("R101","BENGALURU","192.168.0.1");
insert into RTU values("R102","MUMBAI","192.168.0.2");
insert into RTU values("R103","CHENNAI","192.168.0.3");
select * from RTU;

# Now lets try adding duplicate values
insert into RTU values("R104","Mumbai","192.168.0.3");
# Error Code: 1062. Duplicate entry '192.168.0.3' for key 'rtu.IP_Address'

insert into RTU values("R103","Mumbai","192.168.0.4");
# Error Code: 1062. Duplicate entry 'R103' for key 'rtu.PRIMARY'

# but we can still enter anything which is varchar in ip address so lets add check
alter table RTU add check(RTU_ID like 'R%');

insert into RTU values("105","Mumbai","192.168.0.5");
# Error Code: 3819. Check constraint 'rtu_chk_1' is violated.

insert into RTU values("R105","Mumbai","192.168.0.5");

# Now altering the structure of IP_ADDRESS
alter table RTU add check(IP_ADDRESS like '%.%.%.%');

insert into RTU values("R104","New Delhi","192.168.0");
# Error Code: 3819. Check constraint 'rtu_chk_2' is violated.

insert into RTU values("R104","New Delhi","192.168.0.4");

select * from RTU;

# Creating another table with RTU(RTU_ID) as foreign key
create table SENSORS(
SENSOR_ID varchar(15) Primary Key,
RTU_ID varchar(15),
STATUSS varchar(15),
SENSOR_TYPE varchar(15),
REQ_VAL int NOt Null,
CURR_VAL int,
foreign key (RTU_ID) references RTU(RTU_ID),
check(SENSOR_ID like 'S%'),
check(RTU_ID like 'R%'));

select * from Sensors;

insert into Sensors(SENSOR_ID,RTU_ID,STATUSS,REQ_VAL,CURR_VAL) values('S801','R101','ENABLED',34,33);

select * from sensors;

insert into Sensors values('S802','R101','ENABLED','TEMPERATURE',98,90);
insert into Sensors values('S804','R102','ENABLED','PRESSURE',30,32);
insert into Sensors values('S803','R101','DISABLED','TEMPERATURE',96,NULL);
insert into Sensors values('S805','R102','ENABLED','PRESSURE',36,40);

create table users (USER_ID varchar(15) Primary key, USER_NAME varchar(15),ROLE varchar(15),
check(USER_ID like 'U%'));

insert into users values('U501','Prakash','Monitor');
insert into users values('U502','Parthiv','Monitor');
insert into users values('U503','Smitha','Administer');

select * from users;

create table CONTROLLER(
USER_ID varchar(15),
SENSOR_ID  varchar(15),
primary key(USER_ID,SENSOR_ID),
foreign key (USER_ID) references users(USER_ID) on delete cascade on update cascade,
foreign key (SENSOR_ID) references SENSORS(SENSOR_ID) on delete cascade on update cascade);

insert into controller values('U501','S801');
insert into controller values('U503','S803');
insert into controller values('U503','S801');
# IT gave us error: 
# Cannot add or update a child row: a foreign key constraint fails (`assignment2`.`controller`, CONSTRAINT `controller_ibfk_2` FOREIGN KEY (`SENSOR_ID`) REFERENCES `sensors` (`SENSOR_ID`) ON DELETE CASCADE ON UPDATE CASCADE)
# Coz S803 doesnt exist

select * from users;
select * from sensors;

# Now used existing data- Done
insert into controller values('U503','S802');
insert into controller values('U503','S801');

#-----------------------------------------------------------------------------------------------------------------------------------
#-----------------------------------------------------------------------------------------------------------------------------------

# Simple Queries

#-----------------------------------------------------------------------------------------------------------------------------------
# 1.	Fetch details of all the sensors which are disabled

select * from Sensors where STATUSS='disabled';

#-----------------------------------------------------------------------------------------------------------------------------------
#2.	List sensors which are having required value less than current value

select * from sensors where REQ_VAL<CURR_VAL;

#-----------------------------------------------------------------------------------------------------------------------------------
#3. List sensors which are of type TEMPERATURE and required value greater than 96. Sort on required value field.

select * from sensors where SENSOR_TYPE='TEMPERATURE' and REQ_VAL>96;

#-----------------------------------------------------------------------------------------------------------------------------------
#4.	List sensors which has no current values

select * from sensors where CURR_VAL is NULL;
# Here CURR_VAL=NULL didnt worked idk why ?

#-----------------------------------------------------------------------------------------------------------------------------------
# 5.List all sensors which are of type TEMPERATURE & PRESSURE

select SENSOR_ID from sensors where Sensor_Type in ('PRESSURE','TEMPERATURE');

#-----------------------------------------------------------------------------------------------------------------------------------
# 6.List sensors with rtu_id 102 and sensor type pressure and required value greater than 30.

select SENSOR_ID from sensors where RTU_ID='R102' and SEnsor_Type='PRESSURE' and REQ_VAL>30;

#-----------------------------------------------------------------------------------------------------------------------------------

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
