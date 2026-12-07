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

#-----------------------------------------------------------------------------------------------------------------------------------
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Single Row Functions

# 1. Write a query which will display username in upper case, role first letter capitalized and all other letters lower case and length of the username.

SELECT
UPPER(user_name) as USERS,
CONCAT(
UPPER(LEFT(role, 1)),
LOWER(SUBSTRING(role, 2, LENGTH(role))))
as Role,
LENGTH(user_name) as LengthUSERS
FROM users;

#OUTPUT:
# USERS	Role	LengthUSERS
-- PRAKASH	Monitor	7
-- PARTHIV	Administer	7
-- SMITHA	Administer	6


#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# 2. Display percentage of difference between req_value and curr_value as a whole number.

# Floor() rounds up to integer while ceiling() rounds up to last integer
select floor((curr_val-req_val)/(req_val)*100) as DiffPercentage from sensors;

# DiffPercentage
-- -3
-- -9
-- 6
-- -12
-- -12
-- -12
-- -12
-- -17


select ceiling((curr_val-req_val)/(req_val)*100) as DiffPercentage from sensors;

# DiffPercentage
-- -2
-- -8
-- 7
-- -11
-- -12
-- -11
-- -11
-- -16

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# Group Functions
desc sensors;

#1. List how many sensors are present of type PRESSURE.

select count(sensor_id) as NoSensors from sensors group by SENSOR_TYPE having SENSOR_TYPE='PRESSURE';

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#2. Display number of sensors enabled and disabled. Sort on number of sensors

select STATUS,count(sensor_id) as Num from sensors group by STATUS order by Num; 

# STATUS	Num
-- DISABLED	3
-- ENABLED	8


#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#3. List how many sensors are present in each sensor type.

select SENSOR_TYPE,count(sensor_id) as Sensor_Num from sensors group by SENSOR_TYPE;

# SENSOR_TYPE	Sensor_Num
-- PRESSURE		4
-- TEMPERATURE	3
-- BAROMETER	2
-- ULTRASONIC	2


#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#4. List number of sensors under each RTU_ID.

select RTU_ID,count(sensor_id) from sensors group by RTU_ID;

# RTU_ID	count(sensor_id)
-- R101	3
-- R102	4
-- R103	2
-- R104	2


#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#5. Display how many sensors are controlled by each user.
#   Exclude users who are controlling less than 3 sensors and also restrict users with id “U503”.
#   Sort on user_id.

select user_id,count(sensor_id) as Controlling 
from controller group by user_id
having (Controlling>=3) and (user_id!='U503')
order by user_id;

# user_id	Controlling
-- U501	6
-- U502	4

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# JOINS

# 1. Display RTU details alongwith sensor details for all RTU's

select * from RTU as r join sensors as s on r.rtu_id=s.rtu_id;

-- OUTPUT:
# RTU_ID	LOCATION	IP_ADDRESS	SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- R101	BENGALURU	192.168.0.1	S801	R101	ENABLED		PRESSURE	34	33
-- R101	BENGALURU	192.168.0.1	S802	R101	ENABLED		TEMPERATURE	98	90
-- R101	BENGALURU	192.168.0.1	S803	R101	DISABLED	TEMPERATURE	96	
-- R102	MUMBAI		192.168.0.2	S804	R102	ENABLED		PRESSURE	30	32
-- R102	MUMBAI		192.168.0.2	S805	R102	ENABLED		PRESSURE	36	32
-- R102	MUMBAI		192.168.0.2	S806	R102	DISABLED	TEMPERATURE	108	
-- R102	MUMBAI		192.168.0.2	S807	R102	ENABLED		BAROMETER	750	660
-- R103	CHENNAI		192.168.0.3	S808	R103	ENABLED		BAROMETER	780	690
-- R103	CHENNAI		192.168.0.3	S809	R103	ENABLED		ULTRASONIC	510	450
-- R104	NEW DELHI	192.168.0.4	S810	R104	DISABLED	ULTRASONIC	530	
-- R104	NEW DELHI	192.168.0.4	S811	R104	ENABLED		PRESSURE	60	50

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# 2.Display user details and sensor details controlled by each user.

SELECT u.*, s.* 
FROM USERS u
JOIN CONTROLLER c ON u.USER_ID = c.USER_ID
JOIN SENSORS s ON c.SENSOR_ID = s.SENSOR_ID;

-- OUTPUT:
-- USER_ID	USER_NAME	ROLE	SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- U501	PRAKASH	MONITOR	S801	R101	ENABLED	PRESSURE	34	33
-- U501	PRAKASH	MONITOR	S804	R102	ENABLED	PRESSURE	30	32
-- U501	PRAKASH	MONITOR	S806	R102	DISABLED	TEMPERATURE	108	
-- U501	PRAKASH	MONITOR	S807	R102	ENABLED	BAROMETER	750	660
-- U501	PRAKASH	MONITOR	S808	R103	ENABLED	BAROMETER	780	690
-- U501	PRAKASH	MONITOR	S809	R103	ENABLED	ULTRASONIC	510	450
-- U502	PARTHIV	ADMINISTER	S801	R101	ENABLED	PRESSURE	34	33
-- U502	PARTHIV	ADMINISTER	S802	R101	ENABLED	TEMPERATURE	98	90
-- U502	PARTHIV	ADMINISTER	S804	R102	ENABLED	PRESSURE	30	32
-- U502	PARTHIV	ADMINISTER	S810	R104	DISABLED	ULTRASONIC	530	
-- U503	SMITHA	ADMINISTER	S805	R102	ENABLED	PRESSURE	36	32
-- U503	SMITHA	ADMINISTER	S806	R102	DISABLED	TEMPERATURE	108	
-- U503	SMITHA	ADMINISTER	S808	R103	ENABLED	BAROMETER	780	690
-- U503	SMITHA	ADMINISTER	S811	R104	ENABLED	PRESSURE	60	50



#-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#3.Display user details and sensor details controlled by each user alongwith RTU details.

select * from users u
join controller c on c.user_id=u.user_id
join sensors s on s.sensor_id=c.sensor_id
join rtu r on r.rtu_id=s.rtu_id;

-- OUTPUT:
# USER_ID	USER_NAME	ROLE	USER_ID	SENSOR_ID	SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL	RTU_ID	LOCATION	IP_ADDRESS
-- U501	PRAKASH	MONITOR	U501	S801	S801	R101	ENABLED	PRESSURE	34	33	R101	BENGALURU	192.168.0.1
-- U501	PRAKASH	MONITOR	U501	S804	S804	R102	ENABLED	PRESSURE	30	32	R102	MUMBAI	192.168.0.2
-- U501	PRAKASH	MONITOR	U501	S806	S806	R102	DISABLED	TEMPERATURE	108		R102	MUMBAI	192.168.0.2
-- U501	PRAKASH	MONITOR	U501	S807	S807	R102	ENABLED	BAROMETER	750	660	R102	MUMBAI	192.168.0.2
-- U501	PRAKASH	MONITOR	U501	S808	S808	R103	ENABLED	BAROMETER	780	690	R103	CHENNAI	192.168.0.3
-- U501	PRAKASH	MONITOR	U501	S809	S809	R103	ENABLED	ULTRASONIC	510	450	R103	CHENNAI	192.168.0.3
-- U502	PARTHIV	ADMINISTER	U502	S801	S801	R101	ENABLED	PRESSURE	34	33	R101	BENGALURU	192.168.0.1
-- U502	PARTHIV	ADMINISTER	U502	S802	S802	R101	ENABLED	TEMPERATURE	98	90	R101	BENGALURU	192.168.0.1
-- U502	PARTHIV	ADMINISTER	U502	S804	S804	R102	ENABLED	PRESSURE	30	32	R102	MUMBAI	192.168.0.2
-- U502	PARTHIV	ADMINISTER	U502	S810	S810	R104	DISABLED	ULTRASONIC	530		R104	NEW DELHI	192.168.0.4
-- U503	SMITHA	ADMINISTER	U503	S805	S805	R102	ENABLED	PRESSURE	36	32	R102	MUMBAI	192.168.0.2
-- U503	SMITHA	ADMINISTER	U503	S806	S806	R102	DISABLED	TEMPERATURE	108		R102	MUMBAI	192.168.0.2
-- U503	SMITHA	ADMINISTER	U503	S808	S808	R103	ENABLED	BAROMETER	780	690	R103	CHENNAI	192.168.0.3
-- U503	SMITHA	ADMINISTER	U503	S811	S811	R104	ENABLED	PRESSURE	60	50	R104	NEW DELHI	192.168.0.4

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#4.List how many sensors are controlled by each user. Display user_name and count. Sort on count.

# using OVER:
select u.user_id,u.USER_NAME,s.sensor_id,count(s.sensor_id)
over(partition by u.user_id) 
as Sensor_Count
from users as u 
join controller as c on c.user_id=u.user_id
join sensors as s on s.sensor_id=c.sensor_id;

-- OUTPUT:
-- user_id	USER_NAME	sensor_id	Sensor_Count
-- U501	PRAKASH	S809	6
-- U501	PRAKASH	S808	6
-- U501	PRAKASH	S807	6
-- U501	PRAKASH	S806	6
-- U501	PRAKASH	S804	6
-- U501	PRAKASH	S801	6
-- U502	PARTHIV	S810	4
-- U502	PARTHIV	S804	4
-- U502	PARTHIV	S802	4
-- U502	PARTHIV	S801	4
-- U503	SMITHA	S811	4
-- U503	SMITHA	S808	4
-- U503	SMITHA	S806	4
-- U503	SMITHA	S805	4

# using GROUP BY: 
select c.user_id,u.user_name,count(s.sensor_id) as Sensor_Count
from users u
join controller as c on c.user_id=u.user_id
join sensors as s on s.sensor_id=c.sensor_id
group by c.user_id
order by Sensor_Count;

-- OUTPUT:
-- user_id	user_name	Sensor_Count
-- U501	PRAKASH	6
-- U502	PARTHIV	4
-- U503	SMITHA	4

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# 5.Display user details who are controlling sensor_type TEMPERATURE

select u.user_id,u.user_name,u.role from users as u
join controller c on c.user_id=u.user_id
join sensors s on s.sensor_id=c.sensor_id
where s.sensor_type="TEMPERATURE";

-- OUTPUT:
-- user_id	user_name	role
-- U502	PARTHIV	ADMINISTER
-- U501	PRAKASH	MONITOR
-- U503	SMITHA	ADMINISTER

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#6.Display user details that is controlling sensor S801 along with sensor details and location.

select u.user_id,u.user_name,u.role,s.sensor_id,s.sensor_type,s.STATUS,r.RTU_ID,r.location
from users as u
join controller c on u.user_id=c.user_id
join sensors s on c.sensor_id=s.sensor_id
join rtu r on s.rtu_id=r.rtu_id
where s.sensor_id='S801';

-- OUTPUT:
-- # user_id	user_name	role	sensor_id	sensor_type	STATUS	RTU_ID	location
-- U501	PRAKASH	MONITOR	S801	PRESSURE	ENABLED	R101	BENGALURU
-- U502	PARTHIV	ADMINISTER	S801	PRESSURE	ENABLED	R101	BENGALURU

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#SUB-QUERIES

desc USERS;
desc CONTROLLER;
desc RTU;
desc SENSORS;
#--------------------------------------------------------------------------------------------------------------------------------------------------------
#1.	Display sensor details located in CHENNAI

# With using SUB-QUERIES
SELECT s.* FROM SENSORS s WHERE RTU_ID IN
(SELECT r.RTU_ID FROM RTU r WHERE r.LOCATION='CHENNAI');

# OUTPUT:
# SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- S808	R103	ENABLED	BAROMETER	780	690
-- S809	R103	ENABLED	ULTRASONIC	510	450

# With using JOIN
SELECT s.* FROM SENSORS s JOIN RTU r
ON s.RTU_ID=r.RTU_ID
WHERE r.LOCATION='CHENNAI';

# OUTPUT:
# SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- S808	R103	ENABLED	BAROMETER	780	690
-- S809	R103	ENABLED	ULTRASONIC	510	450


#--------------------------------------------------------------------------------------------------------------------------------------------------------
#2.	Display user details controlling sensors in MUMBAI location

# With SUB-QUERIES
SELECT u.* FROM USERS u WHERE USER_ID IN
(SELECT c.USER_ID FROM CONTROLLER c WHERE c.SENSOR_ID IN
(SELECT s.SENSOR_ID FROM SENSORS s WHERE s.RTU_ID IN
(SELECT r.RTU_ID FROM RTU r WHERE r.LOCATION='MUMBAI')) );

# OUTPUT:
# USER_ID	USER_NAME	ROLE
-- U501	PRAKASH	MONITOR
-- U502	PARTHIV	ADMINISTER
-- U503	SMITHA	ADMINISTER

# USING JOINS
SELECT u.*,s.SENSOR_ID FROM USERS u 
JOIN CONTROLLER c ON c.USER_ID=u.USER_ID
JOIN SENSORS s ON s.SENSOR_ID=c.SENSOR_ID
JOIN RTU r ON r.RTU_ID=s.RTU_ID
WHERE r.LOCATION='MUMBAI';

# OUTPUT:
# USER_ID	USER_NAME	ROLE	SENSOR_ID
-- U501	PRAKASH	MONITOR	S804
-- U502	PARTHIV	ADMINISTER	S804
-- U503	SMITHA	ADMINISTER	S805
-- U501	PRAKASH	MONITOR	S806
-- U503	SMITHA	ADMINISTER	S806
-- U501	PRAKASH	MONITOR	S807

# Mixed
select * from users 
where user_id in
(select  u.user_id from users u
join controller c on u.user_id=c.user_id
join sensors s on s.sensor_id=c.sensor_id
join rtu r on r.rtu_id = s.rtu_id
where r.location='MUMBAI'
);

# OUTPUT:
# USER_ID	USER_NAME	ROLE
-- U501	PRAKASH	MONITOR
-- U502	PARTHIV	ADMINISTER
-- U503	SMITHA	ADMINISTER

#--------------------------------------------------------------------------------------------------------------------------------------------------------
#3. Display sensor details controlled by SMITHA

# SUB-QUERIES
SELECT s.* from SENSORS s WHERE SENSOR_ID IN
(SELECT c.SENSOR_ID FROM CONTROLLER c WHERE c.USER_ID IN
(SELECT u.USER_ID FROM USERS u WHERE u.USER_NAME='SMITHA'));

# OUTPUT:
# SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- S805	R102	ENABLED	PRESSURE	36	32
-- S806	R102	DISABLED	TEMPERATURE	108	
-- S808	R103	ENABLED	BAROMETER	780	690
-- S811	R104	ENABLED	PRESSURE	60	50

# USING JOIN
SELECT s.* from SENSORS s
JOIN CONTROLLER c ON s.SENSOR_ID=c.SENSOR_ID
JOIN USERS u ON c.USER_ID=u.USER_ID
WHERE u.USER_NAME='SMITHA'; 

# OUTPUT:
# SENSOR_ID		RTU_ID		STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- S805	R102	ENABLED		PRESSURE	36	32
-- S806	R102	DISABLED	TEMPERATURE	108	
-- S808	R103	ENABLED		BAROMETER	780	690
-- S811	R104	ENABLED		PRESSURE	60	50

#Mixed			
SELECT s.* FROM SENSORS s WHERE SENSOR_ID IN 
(select c.SENSOR_ID FROM CONTROLLER c
join USERS u on u.user_id=c.user_id where u.user_name='SMITHA');

# OUTPUT:
# SENSOR_ID	RTU_ID	STATUS	SENSOR_TYPE	REQ_VAL	CURR_VAL
-- S805	R102	ENABLED	PRESSURE	36	32
-- S806	R102	DISABLED	TEMPERATURE	108	
-- S808	R103	ENABLED	BAROMETER	780	690
-- S811	R104	ENABLED	PRESSURE	60	50

#--------------------------------------------------------------------------------------------------------------------------------------------------------
#4.	Display user details who are controlling sensors with id between S803 and S808
SELECT u.* FROM USERS u WHERE USER_ID IN
(SELECT USER_ID FROM CONTROLLER WHERE SENSOR_ID BETWEEN 'S803' AND 'S808');

# OUTPUT:
# USER_ID	USER_NAME	ROLE
-- U501	PRAKASH	MONITOR
-- U502	PARTHIV	ADMINISTER
-- U503	SMITHA	ADMINISTER

# Using JOIN
SELECT u.*,c.SENSOR_ID FROM USERS u JOIN
CONTROLLER c ON u.USER_ID=c.USER_ID
WHERE c.SENSOR_ID BETWEEN 'S803' AND 'S808';

# OUTPUT:
# USER_ID	USER_NAME	ROLE	SENSOR_ID
-- U501	PRAKASH	MONITOR		S804
-- U501	PRAKASH	MONITOR		S806
-- U501	PRAKASH	MONITOR		S807
-- U501	PRAKASH	MONITOR		S808
-- U502	PARTHIV	ADMINISTER	S804
-- U503	SMITHA	ADMINISTER	S805
-- U503	SMITHA	ADMINISTER	S806
-- U503	SMITHA	ADMINISTER	S808

#--------------------------------------------------------------------------------------------------------------------------------------------------------
#5.	Display user details that are controlling most number of sensors.

# USING SUB_QUERY
SELECT u.*  FROM USERS u WHERE USER_ID IN
(SELECT USER_ID FROM CONTROLLER c GROUP BY USER_ID HAVING COUNT(SENSOR_ID)=
( SELECT COUNT(SENSOR_ID) FROM CONTROLLER GROUP BY USER_ID ORDER BY COUNT(SENSOR_ID) DESC LIMIT 1));

# USER_ID	USER_NAME	ROLE
-- U501	PRAKASH	MONITOR

# JOIN
SELECT u.* FROM USERS u 
JOIN CONTROLLER c ON u.USER_ID=c.USER_ID
GROUP BY USER_ID HAVING COUNT(SENSOR_ID) ORDER BY COUNT(SENSOR_ID) DESC LIMIT 1  ;

# USER_ID	USER_NAME	ROLE
-- U501	PRAKASH	MONITOR

#--------------------------------------------------------------------------------------------------------------------------------------------------------
# 6.Display RTU details which has most number of sensors.

# USING SUBQUERY
SELECT r.* FROM RTU r WHERE RTU_ID IN
(SELECT s.RTU_ID FROM SENSORS s
GROUP BY s.RTU_ID HAVING COUNT(SENSOR_ID) =
(SELECT COUNT(SENSOR_ID) FROM SENSORS GROUP BY RTU_ID ORDER BY COUNT(SENSOR_ID) DESC LIMIT 1));

# OUTPUT
# RTU_ID	LOCATION	IP_ADDRESS
-- R102	MUMBAI	192.168.0.2

# USING JOIN
SELECT r.* FROM RTU r
JOIN SENSORS s ON s.RTU_ID=r.RTU_ID 
GROUP BY(RTU_ID) HAVING COUNT(SENSOR_ID) ORDER BY COUNT(SENSOR_ID) DESC LIMIT 1; 

# RTU_ID	LOCATION	IP_ADDRESS
-- R102	MUMBAI	192.168.0.2

#--------------------------------------------------------------------------------------------------------------------------------------------------------
