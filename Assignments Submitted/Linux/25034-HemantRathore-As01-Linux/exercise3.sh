#     3. Write a shell script to read the number of electricity units consumed and calculate the bill using the following rates:
# First 100 units → ₹2 per unit
# Next 100 units → ₹3 per unit
# Next 100 units → ₹5 per unit
# Above 300 units → ₹7 per unit


line()
{
echo "-------------------------------------------------------------------------------------------------------------------------------------------------"
}

line

echo "Program to Calculate Eletrical Bill from units consumed"

line

echo "Enter the Number of Eletrical Units Consumed: "
read units

if [ $units -gt 300 ]
then
bill=$(( (units - 300) * 7 + 1000 ))

elif [ $units -gt 200 ]
then
bill=$(( (units - 200) * 5 + 500 ))  

elif [ $units -gt 100 ]
then
bill=$(( (units - 100) * 3 + 200 )) 

else
bill=$((units * 2))

fi 


echo "The Bill for $units units of eletricity is : $bill"
line
