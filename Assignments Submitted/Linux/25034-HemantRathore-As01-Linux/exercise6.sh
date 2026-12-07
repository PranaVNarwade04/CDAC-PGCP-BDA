#     6. Write a shell script to read marks obtained by a student and display the result and grade according to the following rules:
# 90–100 → Grade A
# 75–89 → Grade B
# 60–74 → Grade C
# 50–59 → Grade D
# Below 50 → Fail

# writing line function
line()
{
echo "--------------------------------------------------------------------------------------------------------------------------------------"
}

line

echo "Enter Marks Obtained by Student: "
read marks

if [ $marks -ge 90 ] && [ $marks -le 100 ]
then
Grade="A"

elif [ $marks -ge 75 ] && [ $marks -le 89 ]
then 
Grade="B"

elif [ $marks -gt 60 ] && [ $marks -le 74 ]
then 
Grade="C"

elif [ $marks -gt 50 ] && [ $marks -le 59 ]
then 
Grade="D"

elif [ $marks -gt 0 ] && [ $marks -le 49 ]
then 
Grade="F"

else
echo "Enter Correct Marks between 0-100 Only!"
Grade=""

fi

echo "The Student with $marks marks got Grade: $Grade"
line


