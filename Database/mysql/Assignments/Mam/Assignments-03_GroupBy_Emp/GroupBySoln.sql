#----------------------------------------------------------------GROUP BY---------------------------------------------------------------------------

show databases;
use groupbydb;

# table is already created

desc Emp;
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# 1. List all aggregates on salary columns for each department excluding dept 10.

select DEPTNO,sum(sal) from EMP group by DEPTNO having deptno!=10;

# DEPTNO	sum(sal)
# 20		10875.00
# 30		9400.00

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#2. List departments where number of employees are more than 4

SELECT COUNT(empno) AS empcount, deptno FROM emp GROUP BY deptno HAVING empcount > 4; 

# empcount	deptno
# 5			20
# 6			30

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#3.Display jobs with average salary greater than 2000. Order on average salary.

select job,avg(sal) as ASal from emp group by job having ASal>2000 order by Asal;

# job		ASal
# MANAGER	2758.333333
# ANALYST	3000.000000
# PRESIDENT	5000.000000

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#4. List how many employees are their under each manager.

select count(empno) as NoEmp,MGR from emp group by mgr order by  NoEmp desc;

# NoEmp	MGR
# 5		7698
# 3		7839
# 2		7566
# 1		7902
# 1		NULL
# 1		7788
# 1		7782

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# Display the manager number and the salary of the lowest paid employee for that manager.
# Exclude anyone whose manager is not known. Exclude any groups where the minimum salary is $800 or less.
# Sort the output in descending order of salary.

select MGR,min(sal) as MSal
from emp group by mgr
having (mgr is not Null) and (Msal>800)
order by Msal desc; 

# MGR	MSal
#7566	3000.00
#7839	2450.00
#7782	1300.00
#7788	1100.00
#7698	950.00

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------