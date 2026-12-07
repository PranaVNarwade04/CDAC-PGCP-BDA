#  Write a shell script to read a directory name and file extension from the user.
# Find and display all files with the given extension in that directory and its subdirectories. 


line()
{
echo "-------------------------------------------------------------------------------------------------------------------------------------------------------"
}

line

echo "Enter the Name of Directory: "
read dname

if [ -d "$dname" ]
then
echo "Enter the Name of Extention: "
read ext
line


# Printing files with extention and number of such files
echo "Content of Directory: $dname: "
find "$dname" -type f -name "*.$ext"
line

# Finding files in its subdirectories
total_all=$(find "$dname" -type f -name "*.$ext" | wc -l)
echo "Total Number of Files with $ext are: $total_all"
line

else
echo "Directory:$dname Does Not Exist"
line

fi

