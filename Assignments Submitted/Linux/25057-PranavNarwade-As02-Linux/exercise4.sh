# Write a shell script to create a directory and create five files inside it.
# Display the names of all files in the directory and the total number of files. 

line()
{
echo "------------------------------------------------------------------------------------------------------------------------------------------------------"
}

line

echo "Enter the name of directory to be created: "
read directory


if [ -d "$directory" ]
then
echo "Directory $directory Already Exists"

else
mkdir $directory
echo "Created New Directory Named: $directory"
line
fi

cd $directory # getting inside directory
counter=1


while [ $counter -le 5 ]
do

echo "Enter Name of file $counter to be Created: "
read name

touch $name
counter=$((counter+1))
line
done

line

cd ..

line

content=$(ls $directory)
# total=$(echo $content" | wc -l)

total=$(ls "$directory" | wc -l)
echo "Directory $directory has $total no of  files, which are: "
echo "$content"
line
