"""
================================================================================

Level 1: Simple — Employee ID Validator

Problem Description:
Write a function validate_employee_id(emp_id) using regular expressions that 
checks if an employee ID string follows a strict format.

Rules:
1. Must start with exactly 3 uppercase letters (A-Z).
2. Followed by a hyphen (-).
3. Ends with exactly 4 digits (0-9).
4. Must be an exact match of the entire string (use anchors ^ and $).

Examples:
validate_employee_id("ABC-1234")   -> True
validate_employee_id("EMP-9876")   -> True
validate_employee_id("abc-1234")   -> False (lowercase letters)
validate_employee_id("AB-12345")   -> False (wrong counts)

"""
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
import re
def Employee_ID_Validator():
    emp_id=input("Enter ID: ")
    pattern=r"^([A-Z]{3})-([0-9]{4})$"
    result=re.search(pattern,emp_id)
    return(result)

if(Employee_ID_Validator()):
    print("Valid Employee ID")
else:
    print("Invalid Employee ID")

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------