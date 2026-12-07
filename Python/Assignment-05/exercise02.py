"""
Assignment 2: Academic Email Validator

Scenario:
The CDAC academic portal needs to validate user registration submissions so that 
only valid academic emails ending in .edu or .res.in are registered.

Problem Description:
Write a function validate_academic_email(email) that checks if a string is a 
valid academic email address using a regular expression.

Syntax Rules:
1. Username: Must consist only of lowercase letters, numbers, dots, and underscores 
   (a-z, 0-9, ., _). It must contain at least one character.
2. Separator: Must contain exactly one @ symbol.
3. Domain: Must consist of lowercase letters, numbers, dots, and hyphens (a-z, 0-9, ., -).
4. Suffix: The domain must end with either .edu or .res.in (and nothing else).

Validation Rules:
- The regular expression must perform an exact match of the entire string 
  (use boundary markers ^ and $).
- The function must return True if the email matches all criteria, and False otherwise.

print(validate_academic_email("arham.khan@cdac.res.in"))  # Output: True
print(validate_academic_email("lisa_stud12@mit.edu"))      # Output: True
print(validate_academic_email("vinod@gmail.com"))          # Output: False (invalid suffix)
print(validate_academic_email("ALICE@college.edu"))        # Output: False (contains uppercase letters)
print(validate_academic_email("bob@mit.edu.com"))          # Output: False (does not end in .edu or .res.in)
"""

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
import re

def main():
    email=input("Enter Email: ")
    pattern=r"([a-z0-9_.]+)@([a-z0-9-.]+).(edu|res.in)"
    Ans=re.search(pattern,email)
    if(Ans):
        return(True)
    else:
        return(False)

if(main()):
    print(f"Email is Valid")
else:
    print("Invalid Email")

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------