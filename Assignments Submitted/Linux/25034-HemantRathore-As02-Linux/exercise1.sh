# Write a shell script to read a file name from the user and check whether the file exists. If it exists, display its size, number of lines, words, and characters.

line()
{
echo "--------------------------------------------------------------------------------------------------------------------------------------------------------------"
}

line

echo "Enter a file name: "
read file_name

if [ -f "$file_name" ]
then
echo "File does exist"

echo "Size of $file_name is:"
stat -c %s "$file_name"

line

lines=$(wc -l < "$file_name")
words=$(wc -w < "$file_name")
chars=$(wc -m < "$file_name")

echo "Number of Lines in File: $lines"
echo "Number of words in file: $words"
echo "Number of chars in file: $chars"

else
echo "File Does Not Exist"

fi
line

