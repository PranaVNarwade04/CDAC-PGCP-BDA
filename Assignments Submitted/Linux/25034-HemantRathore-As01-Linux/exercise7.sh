# Write a shell script to read an integer and use a while loop to:
#        ◦ Reverse the number.
#        ◦ Find the sum of its digits.
# Example:
# Enter number: 12345
# Reverse = 54321
# Sum of digits = 15

line()
{
echo "-------------------------------------------------------------------------------------------------------------------------------------------------------------"
}

echo "Enter a Number to be Reversed: "
read num
num_copy=$((num))


reversed_num=0
sum_of_digit=0

while [ $num -gt 0 ]
do


counter=$((counter+1))
digit=$((num % 10))
sum_of_digits=$((sum_of_digits + digit))
reversed_num=$((reversed_num * 10  + digit))


num=$((num/10))
done


echo "Original  Number : $num_copy"
echo "Revesered Number : $reversed_num"
echo "Sum of Digtis    : $sum_of_digits"

line
