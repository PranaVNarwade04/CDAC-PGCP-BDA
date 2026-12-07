"""
================================================================================
LEVEL 2: MODERATE ASSIGNMENTS
================================================================================

Level 2: Moderate — Password Complexity Evaluator

Problem Description:
Write a function evaluate_password(password) using regular expressions that checks 
if a user's password string satisfies a set of basic security conditions.

Rules:
1. Length: Must be at least 8 characters long.
2. Character Diversity:
   - Must contain at least one uppercase letter (A-Z).
   - Must contain at least one lowercase letter (a-z).
   - Must contain at least one digit (0-9).
3. The function must return True if the password meets all 3 criteria, and 
   False otherwise.

Examples:
evaluate_password("P@ss1234") -> True
evaluate_password("Secure99") -> True
evaluate_password("secret99") -> False (missing uppercase letter)
evaluate_password("Ab1")      -> False (too short, less than 8 characters)
"""

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
import re

def evaluate_password(password):
    pattern=r"^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9+])(?=.*[@!/$*%?]).{8,}$"
    result=re.search(pattern,password)
    return(result)

print("_"*80)
print(bool(evaluate_password("P@ss1234")))
if(evaluate_password("P@ss1234")):
    print("Valid Password")
else:
    print("Invalid Password")
print("_"*80)

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------


