#   10. Write a shell script that reads a directory name and a file extension from the user.
# Find and display all files having that extension and display the total number of such files.

# Example:
# Enter directory: project
# Enter extension: txt

# Expected output:
# project/java.txt
# project/linux.txt
# project/data.txt
# Total .txt files = 3


line()
{
echo "---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"
}

line

echo "Enter Name of a Directory: "
read dire

echo "Enter Extention of a Directory: "
read ext

line

ls "$dire"/*."$ext"

total=$(ls "$dire"/*."$ext" | wc -l)

echo "Total Number of $ext files : $total"

line


