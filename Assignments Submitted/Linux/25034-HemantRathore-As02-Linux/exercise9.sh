#!/bin/bash
# Write a shell script to automatically create a directory named report and generate a file summary.txt
# containing the number of files, directories, and total lines present in a specified directory.

#!/bin/bash

line()
{
echo "-------------------------------------------------------------------------------------------------------------------------------------------"
}

# FORCE TARGET BASE DIRECTORY (Matches your image path)
BASE_DIR="$HOME/Desktop/assignments/assignment-2/Backup/Report"

line
echo "Summary of Directory Named Report: "
line

# 1. Manage Report Directory using absolute path
if [ -d "$BASE_DIR" ]
then
    echo "Directory Named Report Already Exists..."
else
    echo "Directory Named Report Doesnt Exist >>> Creating New"
    mkdir -p "$BASE_DIR"
    echo "Directory Named Report Created Successfully..."
fi
line

# 2. Get the directory to analyze
echo "Enter Name of Directory of which report has to be made: "
read target

if [ ! -d "$target" ]
then
    echo "Error: Directory '$target' does not exist."
    echo "<<<...EXITING...>>>"
    line
    exit 1
fi

# 3. Calculate stats
file_count=$(find "$target" -maxdepth 1 -type f | wc -l)
dir_count=$(find "$target" -mindepth 1 -maxdepth 1 -type d | wc -l)
line_count=$(find "$target" -maxdepth 1 -type f -exec cat {} + 2>/dev/null | wc -l)

# 4. Write data using the absolute path
{
    echo "Directory Analysis Report for: $target"
    echo "--------------------------------------"
    echo "Total Files: $file_count"
    echo "Total Directories: $dir_count"
    echo "Total Lines across all files: $line_count"
} > "$BASE_DIR/summary.txt"

line
echo "Report successfully written to $BASE_DIR/summary.txt!"
line
