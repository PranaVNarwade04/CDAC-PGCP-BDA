#    2. Write a shell script to read the principal amount, rate of interest and time. Calculate and display the simple interest and total amount.
#  Formula:
# Simple Interest = (Principal × Rate × Time) / 100
# Total Amount = Principal + Simple Interest 


echo "Program to Calculate the Simple Intrest and Total Amount"
echo "---------------------------------------------------------------------------------------------------------------"

echo "Enter Amount : "
read amount

echo "Enter Rate of Intrest: "
read rate

echo "Enter the time in Years: "
read Time

simple_intrest=$((amount*rate*Time/100))
Total_Amount=$((simple_intrest+amount))

echo "For Principal Amount of: $amount, rate: $rate and Time:$time"
echo "Simple Intrest will be : $simple_intrest and Amount: $Total_Amount"



