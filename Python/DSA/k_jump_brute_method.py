import copy

n,space,k=input() # taking input with the help of unpacking
k,n=int(k),int(n) 
arr=input() 
arr=arr.split(" ") # making input array in list

soln=arr.copy() # This copy will be our result

for i in range(len(arr)): 
    curr=(i+k)%(n) # using circular queue
    soln[i]=arr[curr] # replacing values with index

for j in soln:
    print(j,end=" ") # printing in the form of string