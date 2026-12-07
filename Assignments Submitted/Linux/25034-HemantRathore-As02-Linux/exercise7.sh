#!/bin/bash

# Using the same students.csv file,
# write a shell script to display the names and marks of students who scored 80 or above. 
# Use suitable Linux data-processing commands. 

line()
{
echo "------------------------------------------------------------------------------------------------------------------------------------"
}

line

echo "Students Who got marks above 80 are: "
awk -F ',' '$3>=80 {print $1, $2}' students.csv

line
