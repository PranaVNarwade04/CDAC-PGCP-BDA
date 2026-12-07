#     9. Write a shell script to read a file name and perform the following operations:
#        ◦ Check whether the file exists.
#        ◦ Display the file size.
#        ◦ Display the number of lines in the file.
#        ◦ Display the number of words in the file.
#        ◦ Display the number of characters in the file.


line()
{
echo "---------------------------------------------------------------------------------------------------------------------------------"
}

line

echo "Enter File Name: "
read file_name

line

if [ -f "$file_name" ]
then 
echo "File: $file_name Exists"

else
echo "File doesnt Exist"

fi

line

echo "Size of file is $file_size"
stat -c %s $file_name 

line

file_lines=$(wc -l < "$file_name")
file_words=$(wc -w < "$file_name")
file_chars=$(wc -m < "$file_name")

echo "Number of Lines: $file_lines"
echo "Number of Words: $file_words"
echo "Number of Charecters: $file_chars"

line
