# Write a shell script to read a directory name from the user.
# Check whether the directory exists.
# If it does not exist, create the directory and display its contents.


line()
{
echo "----------------------------------------------------------------------------------------------------------------------------------------------------------"
}


echo "Enter Directory Name: "
read Dname

if [ -d "$Dname" ]
then
echo "$Dname Exists"
line

echo "Content of $Dname"
ls "$Dname"

else
echo "$Dname Doesnt Exist"

mkdir "$Dname"
echo "Created Directory Named $Dname"

line

echo "Content of $Dname: "
ls "$Dname"

line

fi
