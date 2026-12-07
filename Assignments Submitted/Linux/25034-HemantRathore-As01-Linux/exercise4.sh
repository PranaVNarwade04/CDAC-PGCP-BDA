# Write a shell script to read a number and check whether the number is positive. Display an appropriate message.

# writing line function
line()
{
echo "-----------------------------------------------------------------------------------------------------------------------------------------------------"
}

line
echo "Enter a number: "
read num


if [ $num -gt 0 ]
then
echo "$num is Positive"

elif [ $num -eq 0 ]
then
echo "$num is Nor Positive nor Negitive its Zero!"

else
echo "$num is Negitive"

fi

line

