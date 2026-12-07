#!/bin/bash

line()
{
    echo "--------------------------------------------------------------------------------"
}

line
echo "System Report"
line

echo "Current User:     $(whoami)"
echo "Host Name:        $(hostname)"
echo "Operating System: $(uname -o)"
echo "Kernel Version:   $(uname -r)"
line

echo "Disk Space Usage:"
df -h --total
line

echo "Memory Usage:"
free -h
line
