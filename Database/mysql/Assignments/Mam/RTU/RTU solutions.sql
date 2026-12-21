#==================================================RTU=======================================================
show databases;
use assignment2;

# Table Sensor, USER and Controller already Present in it

desc sensors;
desc users;
desc controller;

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

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# 2. Display percentage of difference between req_value and curr_value as a whole number.

select floor((curr_val-req_val)/(req_val)*100) as DiffPercentage from sensors;
# Floor() rounds up to integer while ceiling() rounds up to last integer
# DiffPercentage
# -9
#  6
# 11

select ceiling((curr_val-req_val)/(req_val)*100) as DiffPercentage from sensors;

# DiffPercentage
# -8
#  7
# 12

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# Group Functions
desc sensors;

#1. List how many sensors are present of type PRESSURE.

select count(sensor_id) as NoSensors from sensors group by SENSOR_TYPE having SENSOR_TYPE='PRESSURE';

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#2. Display number of sensors enabled and disabled. Sort on number of sensors

select STATUSS,count(sensor_id) as Num from sensors group by STATUSS order by Num; 

# STATUSS	Num
#DISABLED	1
#ENABLED	3

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#3. List how many sensors are present in each sensor type.

select SENSOR_TYPE,count(sensor_id) as Sensor_Num from sensors group by SENSOR_TYPE;

# SENSOR_TYPE	Sensor_Num
# TEMPERATURE	2
# PRESSURE		2

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#4. List number of sensors under each RTU_ID.

select RTU_ID,count(sensor_id) from sensors group by RTU_ID;

# RTU_ID	count(sensor_id)
# R101		2
# R102		2

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#5. Display how many sensors are controlled by each user.
#   Exclude users who are controlling less than 3 sensors and also restrict users with id “U503”.
#   Sort on user_id.


insert into users values('U503','Smitha','Administer');
insert into controller values('U503','S803');
insert into controller values('U501','S805');
insert into controller values('U502','S803');
insert into controller values('U504','S804');
insert into controller values('U502','S802');
insert into controller values('U501','S804');
insert into controller values('U501','S802');
insert into controller values('U501','S803');
insert into controller values('U504','S803');
insert into controller values('U503','S805');

# Adding some more data

select * from users;
select * from sensors;
select * from controller;

select user_id,count(sensor_id) as Controlling 
from controller group by user_id
having (Controlling>=3) and (user_id!='U503')
order by user_id;

# user_id	Controlling
# U501		4	
# U504		3

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------