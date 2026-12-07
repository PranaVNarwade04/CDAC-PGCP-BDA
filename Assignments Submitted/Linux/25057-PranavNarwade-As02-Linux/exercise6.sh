#!/bin/bash

#     6. Consider a CSV file students.csv containing:
 
# Ravi,Java,85
# Priya,Python,92
# Kiran,Java,76
# Anita,Python,88
# Rahul,Java,95

# Write a shell script using cut, sort, and uniq to display the courses and the number of students enrolled in each course


line()
{
echo "----------------------------------------------------------------------------------------------------------------------------------"
}

line

echo "Student per Course: "
cut -d',' -f2 students.csv|grep .|sort|uniq -c

line
