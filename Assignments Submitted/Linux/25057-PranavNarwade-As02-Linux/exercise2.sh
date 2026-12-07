# Write a shell script to read a source file name and destination file name.
# Check whether the source file exists and copy the source file to the destination.
# Display a suitable message after copying. 

line()
{
echo "---------------------------------------------------------------------------------------------------------------------------------------------------"
}

line

echo "Enter the File Name: "
read source

if [ -f "$source" ]
then

echo "Source Exists"

echo "Enter Destination to Copy the Source to: "
read destination

cp "$source" "$destination"
echo "$source file Copied Successfully to $destination"

line

echo "Content of $destination: "
ls "$destination"

else
echo "File Does Not Exist"

fi

line
