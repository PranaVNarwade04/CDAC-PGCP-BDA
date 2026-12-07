#     8. Write a shell script that:
#        ◦ Reads a directory name from the user.
#        ◦ Creates the directory.
#        ◦ Reads three file names from the user.
#        ◦ Creates the three files inside the directory.
#        ◦ Displays the contents of the directory.


line()
{
echo "--------------------------------------------------------------------------------------------------------------------------------"
}


echo "Enter name of Directory to create: "
read direct

mkdir $direct

# getting inside the directory 
cd $direct  

# Taking  3 file  names from user
echo "Enter Name of 1st file: "
read file1

touch $file1
echo "File $file1 created successfully inside $direct Directory"

echo "Enter Name of 2nd file: "
read file2

touch $file2
echo "File $file2 created successfully inside $direct Directory"

echo "Enter Name of 3rd file: "
read file3

touch $file3
echo "File $file3 created successfully inside $direct Directory"

line
#  putting content of directory in variable
echo "Directory $direct contains: " # displaying
ls

line
