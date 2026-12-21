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
update users set USER_ID='U504' where USER_Name = 'Smitha'; # safe mode on?
SET SQL_SAFE_UPDATES = 0;
select * from users; # updated successfully here now lets check Sensor data

select* from controller; # updated U503 to U503 Successfully!

#----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------