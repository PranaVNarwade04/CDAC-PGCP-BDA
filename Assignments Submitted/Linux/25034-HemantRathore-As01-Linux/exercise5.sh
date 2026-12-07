# Write a shell script to read a number and check whether the number is positive. Display an appropriate message.

# writing line function
line()
{
echo "-----------------------------------------------------------------------------------------------------------------------------------------------------"
}

line
echo "Enter a number: "
read num

if [ $(($num % 2)) -eq 0 ]
then
echo "$num is EVEN"

else
echo "$num is ODD"

fi

line

