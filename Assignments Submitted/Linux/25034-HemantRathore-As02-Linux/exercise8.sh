#!/bin/bash

# Write a shell script to automatically create a backup directory
# if it does n! ot exist and copy all .txt files from a data directory 
# into the backup directory.

line()
{
echo "------------------------------------------------------------------------------------------------------------------------------------------------"
}

line
echo "Enter the Name of Source File: "
read source

if [ -d "$source" ]
then
echo "$source Directory Exits"
echo "Enter the Name of Backup Directory:  "
read backup

line
if [ -d "$backup" ]
then 
echo "The $backup Already Exists"

else
echo "$backup DOES'NT exist...Creating New! "
mkdir "$backup"
echo "Created New Directory $backup"
line

fi

cp "$source"/*".txt" "$backup"
echo "Text Files Copied from $source to $backup Successfully!"

else
echo "Source File Doesnt Exist"
echo "<<<...EXITING...>>>"

fi
line
