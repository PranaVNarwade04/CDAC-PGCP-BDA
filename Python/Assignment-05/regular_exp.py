"""This file is to study Reg_exp"""
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Creating function to display Line
def line():
    print("_"*80)
    return()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
import re
string="Farmer has bought 20 ox, 10 years ago which were of 2.5k RS. "
text="ox"
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

first_search=re.match(text,string)
print(f"Match:{first_search}") # matches the first word of string only
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

search=re.search(text,string)
print(f"Search:{search}") # Searches whole expression
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

all=re.findall("2",string)
print(f"Findall:{all}")
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

new_digits=re.findall(r"\d",string)
print(f"{new_digits=}") # Finds all digits in string
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

find_nums=re.findall(r"\d+",string)
print(f"{find_nums=}") # Finds all numbers(seperated by some char) in string
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

find_nums_group=re.findall(r"\d{2}",string) # Groups of 2 are only occuring
print(f"{find_nums_group=}")
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Acc_No="1233-1256-8533" # Here we are substituting * with digits
encrypted_Acc=re.sub(r"\d","*",Acc_No)
print(f"{encrypted_Acc=}")

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Log="Secrete Code:456-234-123. System OK " # Checking on more diverse String
encrypted_Log=re.sub(r"\d","*",Acc_No)
print(f"{encrypted_Log=}") # Result is missing other chars
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Secrete_Code=re.sub("\d+-\d+-\d","***",Log) # All 3 numbers will be replaced by single *** substring while remaining part stays same due to +
print(f"{Secrete_Code=}")
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Alpha_Code=re.sub("[a-z]","*",Log) # Each Alphabet will be of a-z will be replaced by * (* for each alpha)
print(f"{Alpha_Code=}")
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Alpha_Plus_Code=re.sub("[a-z]+","*",Log) # Each Alphabet will be of a-z will be replaced by * but in grouped format(* for each group)
print(f"{Alpha_Plus_Code=}")
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Advanced Split using re

vegi="Tomato, pOTATO ; ONION/         lemon,  Jamun" # pattern is used to split the string into list
vegi_lis=re.split(r"[,;/\s]+",vegi)
print(f"{vegi_lis=}")


line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------s

import re

# Scenario: Extracting server logs or structured IDs
user_data = "ID: Arham_43, Role: Student, Batch: 2026"

# We create 3 capture groups using ()
pattern = r"ID:\s*([A-Za-z0-9_]+),\s*Role:\s*([A-Za-z]+),\s*Batch:\s*(\d+)"

match = re.search(pattern, user_data)

if match:
    print(f"Full Match (group 0): {match.group(0)}") # The entire matched text
    print(f"Username   (group 1): {match.group(1)}") # First set of ()
    print(f"User Role  (group 2): {match.group(2)}") # Second set of ()
    print(f"User Batch (group 3): {match.group(3)}") # Third set of ()


line()
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------



# To check if each word seperated by hyphen has capital letter or not
print(" Checking if each Letter seperated by hyphen has capital letter or not")
string1 = "Sauce-Saw-Cat"
pattern=r"^([a-zA-Z]*[A-Z][a-zA-Z]*)-([a-zA-Z]*[A-Z][a-zA-Z]*)-([a-zA-Z]*[A-Z][a-zA-Z]*)$" # Here starting with kuch bhi chalega but ending should be with capital typa thing happening
result=re.search(pattern,string1)                                   # Thats why errors are occuring
print(f"{result=}")   
print(bool(result))
line()
#-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

"""Difference between .* and *


Example: a.*b means start with an a, followed by zero or more of any characters (.*),
and end with a b (it will match "ab", "axxb", "a-1-9-b", etc.).


Example: a* means match zero or more as (it will match "", "a", "aa", "aaaa").
Used by itself without a preceding character (like just *),
it is invalid regex syntax and will throw an error.

"""
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# To check if each word seperated by hyphen is starting with capital letter or not
print(" Checking if each Letter seperated by hyphen  is starting with capital letter or not")
string1 = "Sauce-Saw-Cat"
pattern=r"^([A-Z][a-zA-Z]*)-([A-Z][a-zA-Z]*)-([A-Z][a-zA-Z]*)$"  #Starting to end seperated by hyphen checking if each word is starting with A-Z and can follow by anything startign wtih a-zA-Z
capital_result=re.search(pattern,string1)         # stil  getting none as ans whyy?                          
print(f"{capital_result=}")
print(bool(capital_result))  
line()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------