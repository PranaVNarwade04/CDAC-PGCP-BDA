# Write a shell script to read the student's name, age and marks. Display the details and calculate the total and average marks for three subjects.

echo "Enter the Name of the Student: "
read student_name

echo "Enter the Age of the Student: "
read student_Age

echo "Enter the marks of 1st subject: "
read marks_1

echo "Enter the marks of 2nd subject: "
read marks_2

echo "Enter the marks of 3rd subject: "
read marks_3

sum=$((marks_1+marks_2+marks_3))

average=$((sum/3))

echo "$student_name which has age: $student_Age has total marks: $sum with average of :$average"
